package cl.duoc.vetcare.controller;

import cl.duoc.vetcare.App;
import cl.duoc.vetcare.Repository.MascotaRepository;
import cl.duoc.vetcare.dao.PersistenciaException;
import cl.duoc.vetcare.model.Gato;
import cl.duoc.vetcare.model.Mascota;
import cl.duoc.vetcare.model.Perro;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController {


    private MascotaRepository repository;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private TextField txtPeso;
    @FXML private TextField txtRaza;
    @FXML private CheckBox chkVacuna;
    @FXML private CheckBox chkIndoor;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;
    @FXML private Label lblMensaje;

    @FXML private TextField txtBuscar;
    @FXML private TableView<Mascota> tblMascotas;
    @FXML private TableColumn<Mascota, Integer> colId;
    @FXML private TableColumn<Mascota, String> colTipo;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, Integer> colEdad;
    @FXML private TableColumn<Mascota, Double> colPeso;
    @FXML private TableColumn<Mascota, String> colCosto;

    private final ObservableList<Mascota> listaMaestra = FXCollections.observableArrayList();
    private FilteredList<Mascota> listaFiltrada;
    private Mascota enEdicion = null;

    public void setRepository(MascotaRepository repository) {
        this.repository = repository;
        cargarTabla();
    }

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Perro", "Gato"));
        cmbTipo.setOnAction(e -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();

        colId.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getId()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colEdad.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getEdad()));
        colPeso.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getPeso()));
        colCosto.setCellValueFactory(d -> new SimpleStringProperty(
                String.format("$%,.0f", d.getValue().calcularCostoConsulta())));


        listaFiltrada = new FilteredList<>(listaMaestra, p -> true);
        tblMascotas.setItems(listaFiltrada);

        if (txtBuscar != null) {
            txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltro(newVal));
        }

        tblMascotas.setPlaceholder(new Label("No hay mascotas para mostrar."));
    }

    private void aplicarFiltro(String texto) {
        String filtro = (texto == null) ? "" : texto.trim().toLowerCase();
        listaFiltrada.setPredicate(m -> {
            if (filtro.isEmpty()) return true;
            if (m.getNombre().toLowerCase().contains(filtro)) return true;
            if (m.getTipo().toLowerCase().contains(filtro)) return true;
            if (m instanceof Perro p && p.getRaza().toLowerCase().contains(filtro)) return true;
            return false;
        });
    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipo.getValue();
        boolean esPerro = "Perro".equals(tipo);
        boolean esGato = "Gato".equals(tipo);

        txtRaza.setDisable(!esPerro);
        chkVacuna.setDisable(!esPerro);
        chkIndoor.setDisable(!esGato);
    }

    private void cargarTabla() {
        if (repository == null) return;
        try {
            listaMaestra.setAll(repository.listarTodas());
        } catch (PersistenciaException e) {
            listaMaestra.clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    @FXML
    private void onRegistrar() {
        Mascota mascota;
        try {
            mascota = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            boolean esNuevo = (enEdicion == null);
            if (!esNuevo) {
                mascota.setId(enEdicion.getId());
            }
            repository.guardar(mascota);
            cargarTabla();
            limpiarFormulario();
            mostrarExito(mascota.getNombre() + " (" + mascota.getTipo() + ") "
                    + (esNuevo ? "registrado" : "actualizado") + " correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private Mascota crearDesdeFormulario() {
        String tipo = cmbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de mascota.");
        }
        String nombre = txtNombre.getText();
        int edad;
        double peso;
        try {
            edad = Integer.parseInt(txtEdad.getText().trim());
            peso = Double.parseDouble(txtPeso.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Edad y peso deben ser valores numéricos válidos.");
        }

        if ("Perro".equals(tipo)) {
            return new Perro(nombre, edad, peso, txtRaza.getText(), chkVacuna.isSelected());
        } else {
            return new Gato(nombre, edad, peso, chkIndoor.isSelected());
        }
    }

    @FXML
    private void onEditar() {
        Mascota sel = tblMascotas.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarError("Selecciona una mascota de la tabla para editar.");
            return;
        }
        enEdicion = sel;
        cmbTipo.setValue(sel.getTipo());
        cmbTipo.setDisable(true);
        txtNombre.setText(sel.getNombre());
        txtEdad.setText(String.valueOf(sel.getEdad()));
        txtPeso.setText(String.valueOf(sel.getPeso()));

        if (sel instanceof Perro p) {
            txtRaza.setText(p.getRaza());
            chkVacuna.setSelected(p.isVacunaAntirrabica());
            chkIndoor.setSelected(false);
        } else if (sel instanceof Gato g) {
            txtRaza.clear();
            chkVacuna.setSelected(false);
            chkIndoor.setSelected(g.isEsIndoor());
        }

        btnGuardar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        mostrarInfo("Editando " + sel.getNombre() + " (" + sel.getTipo() + "). Modifica los datos y presiona Guardar cambios.");
    }


    @FXML
    private void onVerFicha() {
        Mascota sel = tblMascotas.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarError("Selecciona una mascota de la tabla para ver su ficha clínica.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("detalle-view.fxml"));
            Scene scene = new Scene(loader.load());

            var cssUrl = App.class.getResource("Style.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }

            DetalleController detalleController = loader.getController();
            detalleController.setMascota(sel);

            Stage modal = new Stage();
            modal.setTitle("Ficha Clínica – " + sel.getNombre());
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.initOwner(tblMascotas.getScene().getWindow());
            modal.setScene(scene);
            modal.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir la ficha: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        lblMensaje.setText("");
    }

    @FXML
    private void onEliminar() {
        Mascota sel = tblMascotas.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarError("Selecciona una mascota de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + sel.getNombre() + "?");
        confirmacion.setContentText("Esta acción eliminará al paciente de la base de datos.");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                repository.eliminar(sel.getId());
                cargarTabla();
                limpiarFormulario();
                mostrarExito(sel.getNombre() + " eliminado correctamente.");
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    private void limpiarFormulario() {
        enEdicion = null;
        cmbTipo.setDisable(false);
        cmbTipo.setValue(null);
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        txtRaza.clear();
        chkVacuna.setSelected(false);
        chkIndoor.setSelected(false);
        btnGuardar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
    }

    private void mostrarInfo(String msg) {
        lblMensaje.getStyleClass().setAll("badge-info");
        lblMensaje.setText(msg);
    }

    private void mostrarExito(String msg) {
        lblMensaje.getStyleClass().setAll("status-bar-info");
        lblMensaje.setText(msg);
    }

    private void mostrarError(String msg) {
        lblMensaje.getStyleClass().setAll("status-bar-error");
        lblMensaje.setText(msg);
    }
}
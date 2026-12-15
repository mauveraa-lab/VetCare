package cl.duoc.vetcare.controller;

import cl.duoc.vetcare.model.Gato;
import cl.duoc.vetcare.model.Mascota;
import cl.duoc.vetcare.model.Perro;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DetalleController {

    @FXML private Label lblTituloDetalle;
    @FXML private Label lblId;
    @FXML private Label lblNombre;
    @FXML private Label lblTipo;
    @FXML private Label lblEdadPeso;
    @FXML private Label lblExtra;
    @FXML private Label lblDesglose;
    @FXML private Label lblCostoTotal;

    public void setMascota(Mascota m) {
        if (m == null) return;

        lblTituloDetalle.setText("Ficha Clínica: " + m.getNombre());
        lblId.setText("#" + m.getId());
        lblNombre.setText(m.getNombre());
        lblTipo.setText(m.getTipo());
        lblEdadPeso.setText(m.getEdad() + " años / " + m.getPeso() + " kg");

        double costoNormal = m.calcularCostoConsulta();
        double costoConDescuento = m.calcularCostoConsulta(0.10); // Uso de sobrecarga (10% dcto)

        if (m instanceof Perro p) {
            String estadoVacuna = p.isVacunaAntirrabica() ? "Antirrábica al día" : "Sin vacuna antirrábica";
            lblExtra.setText("Raza: " + p.getRaza() + " (" + estadoVacuna + ")");
            lblDesglose.setText("Tarifa base Perro: $20.000"
                    + (p.getPeso() > 25.0 ? " + $5.000 (sobrepeso > 25 kg)" : "")
                    + (!p.isVacunaAntirrabica() ? " + $4.000 (recargo vacuna)" : "")
                    + String.format("\nCon 10%% dcto. cliente frecuente: $%,.0f", costoConDescuento));
        } else if (m instanceof Gato g) {
            lblExtra.setText(g.isEsIndoor() ? "Gato Indoor (vive dentro de casa)" : "Gato Outdoor (acceso al exterior)");
            lblDesglose.setText("Tarifa base Gato: $18.000"
                    + (g.isEsIndoor() ? " + 15% ajuste manejo indoor" : "")
                    + String.format("\nCon 10%% dcto. cliente frecuente: $%,.0f", costoConDescuento));
        }

        lblCostoTotal.setText(String.format("$%,.0f", costoNormal));
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblNombre.getScene().getWindow();
        stage.close();
    }
}
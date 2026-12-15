package cl.duoc.vetcare;

import cl.duoc.vetcare.Repository.MascotaRepository;
import cl.duoc.vetcare.controller.MainController;
import cl.duoc.vetcare.dao.MascotaDAOMySQL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;



public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 920, 620);

        MainController controller = fxmlLoader.getController();
        controller.setRepository(new MascotaRepository(new MascotaDAOMySQL()));

        var cssUrl = App.class.getResource("Style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("Clínica Veterinaria VetCare — Registro de mascotas");
        stage.setScene(scene);
        stage.show();


    }

    public static void main(String[] args) {
        launch();
    }


}
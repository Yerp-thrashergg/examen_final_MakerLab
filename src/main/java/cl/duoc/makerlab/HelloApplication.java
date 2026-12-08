package cl.duoc.makerlab;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MakerLab_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1220, 720);

        stage.setTitle("MakerLab - Gestión de Fabricación Digital");
        stage.setMinWidth(1024);
        stage.setMinHeight(640);
        stage.setScene(scene);
        stage.show();
    }
}
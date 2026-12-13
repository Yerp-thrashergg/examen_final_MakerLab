package cl.duoc.makerlab.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MakerLabController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}

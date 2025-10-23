package com.warehouse.graphic_interface_warehouse_manager2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class GraphicController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}

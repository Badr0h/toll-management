package com.toll.management.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MainController {

    @FXML
    private VBox contentArea;

    @FXML
    private Label statusLabel;

    @FXML
    public void handleStationsButton(ActionEvent event) {
        loadView("/com/toll/management/StationView.fxml");
    }

    @FXML
    public void handleVehiclesButton(ActionEvent event) {
        loadView("/com/toll/management/VehicleView.fxml");
    }

    @FXML
    public void handlePassageButton(ActionEvent event) {
        loadView("/com/toll/management/PassageView.fxml");
    }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();
            contentArea.getChildren().setAll(view);
            statusLabel.setText(fxmlPath.substring(fxmlPath.lastIndexOf("/") + 1) + " loaded.");
        } catch (IOException e) {
            e.printStackTrace();
            statusLabel.setText("Error loading view: " + fxmlPath);
        }
    }
}

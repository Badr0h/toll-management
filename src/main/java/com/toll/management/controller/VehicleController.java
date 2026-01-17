package com.toll.management.controller;

import com.toll.management.model.HeavyVehicle;
import com.toll.management.model.LightVehicle;
import com.toll.management.model.Vehicle;
import com.toll.management.service.VehicleService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class VehicleController {

    @FXML
    private TextField licensePlateField;

    @FXML
    private ComboBox<String> typeComboBox;

    @FXML
    private TextField brandField;

    @FXML
    private TableView<Vehicle> vehicleTable;

    @FXML
    private TableColumn<Vehicle, Integer> idColumn;

    @FXML
    private TableColumn<Vehicle, String> licensePlateColumn;

    @FXML
    private TableColumn<Vehicle, String> typeColumn;

    @FXML
    private TableColumn<Vehicle, String> brandColumn;

    private final VehicleService vehicleService;

    public VehicleController() {
        this.vehicleService = new VehicleService();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        licensePlateColumn.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<>("brand"));

        typeComboBox.setItems(FXCollections.observableArrayList("Light", "Heavy"));

        // Demonstrates downcasting for UI display
        typeColumn.setCellValueFactory(cellData -> {
            Vehicle vehicle = cellData.getValue();
            String type = "Unknown";
            if (vehicle instanceof LightVehicle) {
                type = "Light";
            } else if (vehicle instanceof HeavyVehicle) {
                type = "Heavy";
            }
            return new javafx.beans.property.SimpleStringProperty(type);
        });

        loadVehicles();
    }

    @FXML
    public void addVehicle() {
        String type = typeComboBox.getValue();
        Vehicle newVehicle = null;

        // Upcasting from specific type to Vehicle
        if ("Light".equals(type)) {
            newVehicle = new LightVehicle(0, licensePlateField.getText(), brandField.getText());
        } else if ("Heavy".equals(type)) {
            newVehicle = new HeavyVehicle(0, licensePlateField.getText(), brandField.getText());
        }

        if (newVehicle != null) {
            try {
                vehicleService.addVehicle(newVehicle);
                loadVehicles(); // Refresh table
                licensePlateField.clear();
                brandField.clear();
            } catch (SQLException e) {
                e.printStackTrace(); // Show an alert in a real app
            }
        }
    }

    private void loadVehicles() {
        try {
            // The list from the service is already upcasted
            vehicleTable.setItems(FXCollections.observableArrayList(vehicleService.getAllVehicles()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

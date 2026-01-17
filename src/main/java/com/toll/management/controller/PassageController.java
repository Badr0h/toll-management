package com.toll.management.controller;

import com.toll.management.model.Passage;
import com.toll.management.model.Station;
import com.toll.management.model.Vehicle;
import com.toll.management.service.PassageService;
import com.toll.management.service.StationService;
import com.toll.management.service.VehicleService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;

public class PassageController {

    @FXML
    private ComboBox<Vehicle> vehicleComboBox;

    @FXML
    private ComboBox<Station> stationComboBox;

    @FXML
    private Label feeLabel;

    @FXML
    private TableView<Passage> passageTable;

    @FXML
    private TableColumn<Passage, Integer> idColumn;

    @FXML
    private TableColumn<Passage, String> vehicleColumn;

    @FXML
    private TableColumn<Passage, String> stationColumn;

    @FXML
    private TableColumn<Passage, Timestamp> timeColumn;

    @FXML
    private TableColumn<Passage, BigDecimal> feeColumn;

    private final VehicleService vehicleService;
    private final StationService stationService;
    private final PassageService passageService;

    public PassageController() {
        this.vehicleService = new VehicleService();
        this.stationService = new StationService();
        this.passageService = new PassageService();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        vehicleColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        stationColumn.setCellValueFactory(new PropertyValueFactory<>("stationId"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("passageTime"));
        feeColumn.setCellValueFactory(new PropertyValueFactory<>("fee"));

        loadComboBoxes();
        loadPassages();
    }

    @FXML
    public void registerPassage() {
        Vehicle selectedVehicle = vehicleComboBox.getValue();
        Station selectedStation = stationComboBox.getValue();

        if (selectedVehicle != null && selectedStation != null) {
            passageService.registerPassage(selectedVehicle, selectedStation);
            feeLabel.setText("Fee: " + selectedVehicle.calculateFee().toString());
            // The table will not refresh immediately due to the background thread.
            // For a better UX, we could add the passage to the table directly.
        }
    }

    private void loadComboBoxes() {
        try {
            vehicleComboBox.setItems(FXCollections.observableArrayList(vehicleService.getAllVehicles()));
            stationComboBox.setItems(FXCollections.observableArrayList(stationService.getAllStations()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadPassages() {
        try {
            passageTable.setItems(FXCollections.observableArrayList(passageService.getAllPassages()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

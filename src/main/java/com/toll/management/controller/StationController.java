package com.toll.management.controller;

import com.toll.management.model.Station;
import com.toll.management.service.StationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class StationController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField locationField;

    @FXML
    private TableView<Station> stationTable;

    @FXML
    private TableColumn<Station, Integer> idColumn;

    @FXML
    private TableColumn<Station, String> nameColumn;

    @FXML
    private TableColumn<Station, String> locationColumn;

    private final StationService stationService;

    public StationController() {
        this.stationService = new StationService();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));
        loadStations();
    }

    @FXML
    public void addStation() {
        try {
            Station newStation = new Station(0, nameField.getText(), locationField.getText());
            stationService.addStation(newStation);
            loadStations(); // Refresh table
            nameField.clear();
            locationField.clear();
        } catch (SQLException e) {
            e.printStackTrace(); // Show an alert in a real app
        }
    }

    private void loadStations() {
        try {
            stationTable.setItems(FXCollections.observableArrayList(stationService.getAllStations()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

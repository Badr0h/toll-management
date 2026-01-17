package com.toll.management.service;

import com.toll.management.dao.VehicleDAO;
import com.toll.management.model.Vehicle;

import java.sql.SQLException;
import java.util.List;

public class VehicleService {

    private final VehicleDAO vehicleDAO = new VehicleDAO();

    public void addVehicle(Vehicle vehicle) throws SQLException {
        vehicleDAO.addVehicle(vehicle);
    }

    public List<Vehicle> getAllVehicles() throws SQLException {
        // This list is upcasted, containing both LightVehicle and HeavyVehicle objects.
        return vehicleDAO.getAllVehicles();
    }
}

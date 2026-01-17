package com.toll.management.dao;

import com.toll.management.model.HeavyVehicle;
import com.toll.management.model.LightVehicle;
import com.toll.management.model.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    public void addVehicle(Vehicle vehicle) throws SQLException {
        String sql = "INSERT INTO vehicles (license_plate, type, brand) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, vehicle.getLicensePlate());
            // Downcasting to get specific type
            if (vehicle instanceof LightVehicle) {
                pstmt.setString(2, "Light");
            } else if (vehicle instanceof HeavyVehicle) {
                pstmt.setString(2, "Heavy");
            }
            pstmt.setString(3, vehicle.getBrand());
            pstmt.executeUpdate();
        }
    }

    public List<Vehicle> getAllVehicles() throws SQLException {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String licensePlate = rs.getString("license_plate");
                String type = rs.getString("type");
                String brand = rs.getString("brand");

                // Upcasting from specific vehicle types to the general Vehicle type
                if ("Light".equalsIgnoreCase(type)) {
                    vehicles.add(new LightVehicle(id, licensePlate, brand));
                } else if ("Heavy".equalsIgnoreCase(type)) {
                    vehicles.add(new HeavyVehicle(id, licensePlate, brand));
                }
            }
        }
        return vehicles;
    }
}

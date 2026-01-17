package com.toll.management.dao;

import com.toll.management.model.Station;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StationDAO {

    public void addStation(Station station) throws SQLException {
        String sql = "INSERT INTO stations (name, location) VALUES (?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, station.getName());
            pstmt.setString(2, station.getLocation());
            pstmt.executeUpdate();
        }
    }

    public List<Station> getAllStations() throws SQLException {
        List<Station> stations = new ArrayList<>();
        String sql = "SELECT * FROM stations";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                stations.add(new Station(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("location")
                ));
            }
        }
        return stations;
    }
}

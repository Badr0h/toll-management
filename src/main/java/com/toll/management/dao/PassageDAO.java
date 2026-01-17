package com.toll.management.dao;

import com.toll.management.model.Passage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassageDAO {

    public void addPassage(Passage passage) throws SQLException {
        String sql = "INSERT INTO passages (vehicle_id, station_id, fee, passage_time) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, passage.getVehicleId());
            pstmt.setInt(2, passage.getStationId());
            pstmt.setBigDecimal(3, passage.getFee());
            pstmt.setTimestamp(4, passage.getPassageTime());
            pstmt.executeUpdate();
        }
    }

    public List<Passage> getAllPassages() throws SQLException {
        List<Passage> passages = new ArrayList<>();
        String sql = "SELECT * FROM passages";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                passages.add(new Passage(
                        rs.getInt("id"),
                        rs.getInt("vehicle_id"),
                        rs.getInt("station_id"),
                        rs.getTimestamp("passage_time"),
                        rs.getBigDecimal("fee")
                ));
            }
        }
        return passages;
    }
}

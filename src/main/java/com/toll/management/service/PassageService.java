package com.toll.management.service;

import com.toll.management.dao.PassageDAO;
import com.toll.management.model.Passage;
import com.toll.management.model.Station;
import com.toll.management.model.Vehicle;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class PassageService {

    private final PassageDAO passageDAO = new PassageDAO();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public void registerPassage(Vehicle vehicle, Station station) {
        BigDecimal fee = vehicle.calculateFee();
        Passage passage = new Passage(0, vehicle.getId(), station.getId(), new Timestamp(System.currentTimeMillis()), fee);

        // Using a background thread to save the passage to the database and log it to a file.
        // This keeps the UI responsive.
        executor.submit(() -> {
            try {
                passageDAO.addPassage(passage);
                LogUtil.logPassage(passage, vehicle, station);
            } catch (SQLException e) {
                e.printStackTrace(); // Proper error handling should be implemented
            }
        });
    }

    public List<Passage> getAllPassages() throws SQLException {
        return passageDAO.getAllPassages();
    }

    /**
     * Demonstrates Java Streams: filtering passages by station.
     */
    public List<Passage> getPassagesByStation(int stationId) throws SQLException {
        return getAllPassages().stream()
                .filter(p -> p.getStationId() == stationId)
                .collect(Collectors.toList());
    }

    /**
     * Demonstrates Java Streams: calculating total revenue.
     */
    public BigDecimal getTotalRevenue() throws SQLException {
        return getAllPassages().stream()
                .map(Passage::getFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Demonstrates Java Streams: counting total passages.
     */
    public long getTotalPassageCount() throws SQLException {
        return getAllPassages().stream().count();
    }

    public void shutdown() {
        executor.shutdown();
    }
}

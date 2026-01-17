package com.toll.management.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Represents a vehicle passage through a toll station.
 * This is a simple POJO for holding passage data.
 */
public class Passage {
    private int id;
    private int vehicleId;
    private int stationId;
    private Timestamp passageTime;
    private BigDecimal fee;

    public Passage(int id, int vehicleId, int stationId, Timestamp passageTime, BigDecimal fee) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.stationId = stationId;
        this.passageTime = passageTime;
        this.fee = fee;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getStationId() {
        return stationId;
    }

    public Timestamp getPassageTime() {
        return passageTime;
    }

    public BigDecimal getFee() {
        return fee;
    }
}

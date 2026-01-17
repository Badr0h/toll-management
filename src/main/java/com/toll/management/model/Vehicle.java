package com.toll.management.model;

import java.math.BigDecimal;

/**
 * Abstract class representing a vehicle.
 * This demonstrates the OOP principle of abstraction.
 */
public abstract class Vehicle {
    protected int id;
    protected String licensePlate;
    protected String brand;

    public Vehicle(int id, String licensePlate, String brand) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.brand = brand;
    }

    public int getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public String toString() {
        return licensePlate;
    }

    /**
     * Abstract method to calculate the toll fee.
     * This demonstrates polymorphism, as each subclass will provide its own implementation.
     */
    public abstract BigDecimal calculateFee();
}

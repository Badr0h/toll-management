package com.toll.management.model;

import java.math.BigDecimal;

/**
 * Represents a light vehicle, inheriting from the Vehicle class.
 * This demonstrates the OOP principle of inheritance.
 */
public class LightVehicle extends Vehicle {

    private static final BigDecimal FEE = new BigDecimal("5.50");

    public LightVehicle(int id, String licensePlate, String brand) {
        super(id, licensePlate, brand);
    }

    @Override
    public BigDecimal calculateFee() {
        return FEE;
    }
}

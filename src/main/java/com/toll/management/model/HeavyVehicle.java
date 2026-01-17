package com.toll.management.model;

import java.math.BigDecimal;

/**
 * Represents a heavy vehicle, inheriting from the Vehicle class.
 * This demonstrates the OOP principle of inheritance.
 */
public class HeavyVehicle extends Vehicle {

    private static final BigDecimal FEE = new BigDecimal("12.75");

    public HeavyVehicle(int id, String licensePlate, String brand) {
        super(id, licensePlate, brand);
    }

    @Override
    public BigDecimal calculateFee() {
        return FEE;
    }
}

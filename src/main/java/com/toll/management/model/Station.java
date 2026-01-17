package com.toll.management.model;

/**
 * Represents a toll station.
 * This is a simple POJO (Plain Old Java Object) for holding station data.
 */
public class Station {
    private int id;
    private String name;
    private String location;

    public Station(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return name;
    }
}

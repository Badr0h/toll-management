package com.toll.management.service;

import com.toll.management.model.Passage;
import com.toll.management.model.Station;
import com.toll.management.model.Vehicle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Utility class for logging passages to a file.
 * This demonstrates Java I/O.
 */
public class LogUtil {

    private static final String LOG_FILE = "passages.log";

    public static void logPassage(Passage passage, Vehicle vehicle, Station station) {
        String logEntry = String.format("Passage at %s: Vehicle [%s], Station [%s], Fee [%.2f]\n",
                passage.getPassageTime(),
                vehicle.getLicensePlate(),
                station.getName(),
                passage.getFee());

        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(logEntry);
        } catch (IOException e) {
            e.printStackTrace(); // Proper error handling should be implemented
        }
    }
}

package com.toll.management.service;

import com.toll.management.dao.StationDAO;
import com.toll.management.model.Station;

import java.sql.SQLException;
import java.util.List;

public class StationService {

    private final StationDAO stationDAO = new StationDAO();

    public void addStation(Station station) throws SQLException {
        stationDAO.addStation(station);
    }

    public List<Station> getAllStations() throws SQLException {
        return stationDAO.getAllStations();
    }
}

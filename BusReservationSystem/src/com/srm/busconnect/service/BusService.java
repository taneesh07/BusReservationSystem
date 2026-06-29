package com.srm.busconnect.service;

import com.srm.busconnect.model.Bus;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class BusService {
    private DataStore dataStore = DataStore.getInstance();

    public List<String> getAllCities() {
        return dataStore.getCities();
    }

    public List<Bus> searchBuses(String from, String to, LocalDate date) {
        return dataStore.getBuses().stream()
                .filter(b -> b.getSource().equalsIgnoreCase(from) &&
                        b.getDestination().equalsIgnoreCase(to) &&
                        b.getDepartureTime().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    public Bus getBusById(String busId) {
        return dataStore.getBuses().stream()
                .filter(b -> b.getBusId().equals(busId))
                .findFirst()
                .orElse(null);
    }
}

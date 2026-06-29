package com.srm.busconnect.service;

import com.srm.busconnect.model.*;
import java.time.LocalDateTime;
import java.util.*;

public class DataStore {
    private static DataStore instance;
    private List<User> users;
    private List<Bus> buses;
    private List<Booking> bookings;
    private List<String> cities;

    private DataStore() {
        users = new ArrayList<>();
        buses = new ArrayList<>();
        bookings = new ArrayList<>();
        cities = new ArrayList<>();
        initializeCities();
        initializeMockBuses();
        initializeMockUsers();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    private void initializeCities() {
        String[] indianCities = {
                "Chennai", "Bangalore", "Hyderabad", "Mumbai", "Pune", "Delhi", "Kolkata",
                "Coimbatore", "Madurai", "Trichy", "Salem", "Tirunelveli", "Vellore",
                "Pondicherry", "Mysore", "Trivandrum", "Kochi", "Vijayawada", "Visakhapatnam",
                "Ahmedabad", "Jaipur", "Surat", "Lucknow", "Kanpur", "Nagpur", "Indore",
                "Thane", "Bhopal", "Patna", "Ludhiana", "Agra"
        };
        cities.addAll(Arrays.asList(indianCities));
        Collections.sort(cities);
    }

    private void initializeMockBuses() {
        // Mocking some buses
        // Bus 1: Chennai -> Bangalore
        buses.add(new Bus(
                "BUS001", "SRM Express", "AC Sleeper", "Chennai", "Bangalore",
                LocalDateTime.now().plusDays(1).withHour(22).withMinute(0),
                LocalDateTime.now().plusDays(2).withHour(6).withMinute(0),
                850.00, 30));

        // Bus 2: Chennai -> Hyderabad
        buses.add(new Bus(
                "BUS002", "Orange Travels", "AC Semi-Sleeper", "Chennai", "Hyderabad",
                LocalDateTime.now().plusDays(1).withHour(20).withMinute(0),
                LocalDateTime.now().plusDays(2).withHour(8).withMinute(0),
                1200.00, 40));

        // Bus 3: Bangalore -> Mumbai
        buses.add(new Bus(
                "BUS003", "VRL Travels", "Non-AC Seater", "Bangalore", "Mumbai",
                LocalDateTime.now().plusDays(1).withHour(18).withMinute(0),
                LocalDateTime.now().plusDays(2).withHour(10).withMinute(0),
                1500.00, 40));

        // Add more routes for better testing
        buses.add(new Bus(
                "BUS004", "KPN Travels", "AC Sleeper", "Bangalore", "Chennai",
                LocalDateTime.now().plusDays(1).withHour(23).withMinute(0),
                LocalDateTime.now().plusDays(2).withHour(5).withMinute(0),
                900.00, 30));
    }

    private void initializeMockUsers() {
        // Admin/Demo User
        users.add(new User("admin@srm.com", "9999999999", "Admin User", "admin123"));
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Bus> getBuses() {
        return buses;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<String> getCities() {
        return cities;
    }
}

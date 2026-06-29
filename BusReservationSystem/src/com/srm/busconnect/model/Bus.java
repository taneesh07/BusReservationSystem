package com.srm.busconnect.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bus implements Serializable {
    private static final long serialVersionUID = 1L;
    private String busId;
    private String busName;
    private String type; // AC, Non-AC, Sleeper, Seater
    private String source;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private int totalSeats;
    private List<Seat> seats;

    public Bus(String busId, String busName, String type, String source, String destination,
            LocalDateTime departureTime, LocalDateTime arrivalTime, double price, int totalSeats) {
        this.busId = busId;
        this.busName = busName;
        this.type = type;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.totalSeats = totalSeats;
        this.seats = new ArrayList<>();
        initializeSeats();
    }

    private void initializeSeats() {
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat(i, Seat.Status.AVAILABLE));
        }
    }

    // Getters and Setters
    public String getBusId() {
        return busId;
    }

    public String getBusName() {
        return busName;
    }

    public String getType() {
        return type;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public int getAvailableSeatsCount() {
        return (int) seats.stream().filter(s -> s.getStatus() == Seat.Status.AVAILABLE).count();
    }
}

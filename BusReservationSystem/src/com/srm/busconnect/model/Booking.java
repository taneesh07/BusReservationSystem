package com.srm.busconnect.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum BookingStatus {
        CONFIRMED, CANCELLED
    }

    private String bookingId;
    private User user;
    private Bus bus;
    private List<Integer> seatNumbers;
    private List<Passenger> passengers;
    private double totalAmount;
    private LocalDateTime bookingDate;
    private BookingStatus status;

    public Booking(String bookingId, User user, Bus bus, List<Integer> seatNumbers,
            List<Passenger> passengers, double totalAmount) {
        this.bookingId = bookingId;
        this.user = user;
        this.bus = bus;
        this.seatNumbers = seatNumbers;
        this.passengers = passengers;
        this.totalAmount = totalAmount;
        this.bookingDate = LocalDateTime.now();
        this.status = BookingStatus.CONFIRMED;
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }

    public User getUser() {
        return user;
    }

    public Bus getBus() {
        return bus;
    }

    public List<Integer> getSeatNumbers() {
        return seatNumbers;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}

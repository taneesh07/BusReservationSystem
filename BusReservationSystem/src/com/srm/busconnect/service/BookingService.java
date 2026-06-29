package com.srm.busconnect.service;

import com.srm.busconnect.model.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BookingService {
    private DataStore dataStore = DataStore.getInstance();

    public Booking createBooking(User user, Bus bus, List<Integer> seatNumbers, List<Passenger> passengers) {
        double totalAmount = bus.getPrice() * seatNumbers.size();

        // Update seat status
        for (Integer seatNum : seatNumbers) {
            bus.getSeats().get(seatNum - 1).setStatus(Seat.Status.BOOKED);
        }

        Booking booking = new Booking(
                UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                user,
                bus,
                seatNumbers,
                passengers,
                totalAmount);

        dataStore.getBookings().add(booking);

        // Simulate Notification
        sendNotification(booking);

        return booking;
    }

    public List<Booking> getUserBookings(User user) {
        return dataStore.getBookings().stream()
                .filter(b -> b.getUser().getEmail().equals(user.getEmail()))
                .collect(Collectors.toList());
    }

    public void cancelBooking(String bookingId) {
        Booking booking = dataStore.getBookings().stream()
                .filter(b -> b.getBookingId().equals(bookingId))
                .findFirst()
                .orElse(null);

        if (booking != null) {
            booking.setStatus(Booking.BookingStatus.CANCELLED);

            // Release seats
            Bus bus = booking.getBus();
            for (Integer seatNum : booking.getSeatNumbers()) {
                bus.getSeats().get(seatNum - 1).setStatus(Seat.Status.AVAILABLE);
            }

            System.out.println("Booking Cancelled: " + bookingId);
            System.out.println("Email/SMS notification sent for cancellation.");
        }
    }

    private void sendNotification(Booking booking) {
        System.out.println("=========================================");
        System.out.println("BOOKING CONFIRMED: " + booking.getBookingId());
        System.out.println("SMS Sent to: " + booking.getUser().getMobile());
        System.out.println("Email Sent to: " + booking.getUser().getEmail());
        System.out.println("=========================================");
    }
}

package BusReservationSystem.javafx_ui;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataStore {
    private static DataStore instance;
    private List<Models.User> users;
    private List<Models.Bus> buses;
    private List<Models.Booking> bookings;
    private Models.User currentUser;

    private DataStore() {
        users = new ArrayList<>();
        buses = new ArrayList<>();
        bookings = new ArrayList<>();

        // Dummy Data
        users.add(new Models.User("9876543210", "password", "John Doe"));

        buses.add(new Models.Bus(101, "IntrCity SmartBus", "AC Sleeper", "Chennai", "Bangalore",
                LocalTime.of(22, 0), LocalTime.of(6, 0), 850.0, 30));
        buses.add(new Models.Bus(102, "SRM Transports", "Non-AC Seater", "Chennai", "Bangalore",
                LocalTime.of(20, 30), LocalTime.of(4, 30), 550.0, 40));
        buses.add(new Models.Bus(103, "KPN Travels", "Volvo Multi-Axle", "Chennai", "Bangalore",
                LocalTime.of(23, 15), LocalTime.of(7, 0), 1100.0, 30));
        buses.add(new Models.Bus(104, "Orange Travels", "AC Sleeper", "Bangalore", "Hyderabad",
                LocalTime.of(21, 0), LocalTime.of(5, 0), 900.0, 30));
    }

    public static DataStore getInstance() {
        if (instance == null)
            instance = new DataStore();
        return instance;
    }

    public boolean validateLogin(String mobile, String password) {
        Optional<Models.User> user = users.stream()
                .filter(u -> u.getMobile().equals(mobile) && u.getPassword().equals(password))
                .findFirst();
        if (user.isPresent()) {
            currentUser = user.get();
            return true;
        }
        return false;
    }

    public void registerUser(String mobile, String password, String name) {
        users.add(new Models.User(mobile, password, name));
    }

    public Models.User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    public List<Models.Bus> searchBuses(String from, String to) {
        return buses.stream()
                .filter(b -> b.getSource().equalsIgnoreCase(from) && b.getDestination().equalsIgnoreCase(to))
                .collect(Collectors.toList());
    }

    public Models.Bus getBus(int id) {
        return buses.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public void addBooking(Models.Booking booking) {
        bookings.add(booking);
        // Update seats
        Models.Bus bus = getBus(booking.getBusId());
        if (bus != null) {
            for (Models.Seat seat : bus.getSeats()) {
                if (booking.getSeatNumbers().contains(seat.getNumber())) {
                    seat.setBooked(true);
                }
            }
        }
    }

    public List<Models.Booking> getUserBookings() {
        if (currentUser == null)
            return new ArrayList<>();
        return bookings.stream()
                .filter(b -> b.getUserMobile().equals(currentUser.getMobile()))
                .collect(Collectors.toList());
    }

    public void cancelBooking(String bookingId) {
        Optional<Models.Booking> bookingOpt = bookings.stream()
                .filter(b -> b.getBookingId().equals(bookingId))
                .findFirst();

        if (bookingOpt.isPresent()) {
            Models.Booking booking = bookingOpt.get();
            booking.setStatus("CANCELLED");

            // Free up seats
            Models.Bus bus = getBus(booking.getBusId());
            if (bus != null) {
                for (Models.Seat seat : bus.getSeats()) {
                    if (booking.getSeatNumbers().contains(seat.getNumber())) {
                        seat.setBooked(false);
                    }
                }
            }
        }
    }
}

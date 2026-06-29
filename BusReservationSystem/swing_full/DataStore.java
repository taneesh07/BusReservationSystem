package BusReservationSystem.swing_full;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

public class DataStore {
    private static DataStore instance;
    private List<Models.User> users;
    private List<Models.Bus> buses;
    private List<Models.Booking> bookings;
    private Models.User currentUser;
    private List<String> cities;

    private DataStore() {
        users = new ArrayList<>();
        buses = new ArrayList<>();
        bookings = new ArrayList<>();

        // 30+ Major Indian Cities
        cities = Arrays.asList(
                "Chennai", "Bangalore", "Hyderabad", "Mumbai", "Pune", "Delhi", "Coimbatore", "Madurai",
                "Trichy", "Salem", "Tirunelveli", "Kochi", "Trivandrum", "Vijayawada", "Visakhapatnam",
                "Tirupati", "Mysore", "Mangalore", "Hubli", "Belgaum", "Goa", "Ahmedabad", "Surat",
                "Vadodara", "Jaipur", "Udaipur", "Kolkata", "Bhubaneswar", "Patna", "Lucknow", "Varanasi",
                "Agra", "Chandigarh", "Amritsar");

        // Dummy Users
        users.add(new Models.User("9876543210", "password", "John Doe"));

        initializeBuses();
    }

    private void initializeBuses() {
        // Generate random buses for city pairs
        Random rand = new Random();
        int busIdCounter = 1000;
        String[] operators = { "IntrCity SmartBus", "SRM Transports", "KPN Travels", "Orange Travels", "VRL Logistics",
                "Neeta Travels", "MSRTC Shivneri", "RSRTC Volvo" };
        String[] types = { "AC Sleeper", "Non-AC Seater", "Volvo Multi-Axle", "AC Seater", "Non-AC Sleeper" };

        // For each city, create connections to 3-5 random other cities
        for (String source : cities) {
            for (int i = 0; i < 3; i++) { // Ensure at least 3 connections per city
                String dest = cities.get(rand.nextInt(cities.size()));
                if (!source.equals(dest)) {
                    // Create 2-3 buses for this route
                    for (int j = 0; j < rand.nextInt(2) + 2; j++) {
                        String operator = operators[rand.nextInt(operators.length)];
                        String type = types[rand.nextInt(types.length)];
                        LocalTime dep = LocalTime.of(rand.nextInt(24), rand.nextInt(60));
                        LocalTime arr = dep.plusHours(rand.nextInt(8) + 4); // 4-12 hours duration
                        double price = 400 + rand.nextInt(1500); // 400-1900 price

                        buses.add(new Models.Bus(busIdCounter++, operator, type, source, dest, dep, arr, price,
                                30 + rand.nextInt(20)));
                    }
                }
            }
        }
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

    public boolean registerUser(String name, String mobile, String email, String password) {
        if (users.stream().anyMatch(u -> u.getMobile().equals(mobile)))
            return false;
        users.add(new Models.User(mobile, password, name));
        return true;
    }

    public Models.User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    public List<String> getCities() {
        return cities;
    }

    public List<Models.Bus> searchBuses(String from, String to) {
        List<Models.Bus> results = buses.stream()
                .filter(b -> b.getSource().equalsIgnoreCase(from) && b.getDestination().equalsIgnoreCase(to))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            generateBusesForRoute(from, to);
            results = buses.stream()
                    .filter(b -> b.getSource().equalsIgnoreCase(from) && b.getDestination().equalsIgnoreCase(to))
                    .collect(Collectors.toList());
        }
        return results;
    }

    private void generateBusesForRoute(String from, String to) {
        Random rand = new Random();
        String[] operators = { "IntrCity SmartBus", "SRM Transports", "KPN Travels", "Orange Travels", "VRL Logistics",
                "Neeta Travels", "MSRTC Shivneri", "RSRTC Volvo", "Zingbus", "Chartered Bus" };
        String[] types = { "AC Sleeper", "Non-AC Seater", "Volvo Multi-Axle", "AC Seater", "Non-AC Sleeper",
                "Bharat Benz AC Sleeper" };

        int numBuses = 5 + rand.nextInt(5); // Generate 5-10 buses

        for (int i = 0; i < numBuses; i++) {
            int id = 10000 + buses.size() + rand.nextInt(10000);
            String operator = operators[rand.nextInt(operators.length)];
            String type = types[rand.nextInt(types.length)];
            LocalTime dep = LocalTime.of(rand.nextInt(24), rand.nextInt(60));
            LocalTime arr = dep.plusHours(4 + rand.nextInt(12));
            double price = 400 + rand.nextInt(2000);

            buses.add(new Models.Bus(id, operator, type, from, to, dep, arr, price, 30 + rand.nextInt(20)));
        }
    }

    public Models.Bus getBus(int id) {
        return buses.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public void addBooking(Models.Booking booking) {
        bookings.add(booking);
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

            // Refund to wallet
            if (currentUser != null && booking.getUserMobile().equals(currentUser.getMobile())) {
                updateWallet(booking.getTotalAmount());
            }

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

    public void updateWallet(double amount) {
        if (currentUser != null) {
            double newBalance = currentUser.getWalletBalance() + amount;
            currentUser.setWalletBalance(newBalance);
        }
    }
}

package BusReservationSystem.swing_full;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Models {

    public static class User {
        private String mobile;
        private String password;
        private String name;
        private double walletBalance;

        public User(String mobile, String password, String name) {
            this.mobile = mobile;
            this.password = password;
            this.name = name;
            this.walletBalance = 5000.0; // Default mock balance
        }

        public String getMobile() {
            return mobile;
        }

        public String getPassword() {
            return password;
        }

        public String getName() {
            return name;
        }

        public double getWalletBalance() {
            return walletBalance;
        }

        public void setWalletBalance(double balance) {
            this.walletBalance = balance;
        }
    }

    public static class Bus {
        private int id;
        private String name;
        private String type;
        private String source;
        private String destination;
        private LocalTime departureTime;
        private LocalTime arrivalTime;
        private double price;
        private List<Seat> seats;

        public Bus(int id, String name, String type, String source, String destination,
                LocalTime dep, LocalTime arr, double price, int totalSeats) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.source = source;
            this.destination = destination;
            this.departureTime = dep;
            this.arrivalTime = arr;
            this.price = price;
            this.seats = new ArrayList<>();
            for (int i = 1; i <= totalSeats; i++) {
                seats.add(new Seat("S" + i));
            }
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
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

        public LocalTime getDepartureTime() {
            return departureTime;
        }

        public LocalTime getArrivalTime() {
            return arrivalTime;
        }

        public double getPrice() {
            return price;
        }

        public List<Seat> getSeats() {
            return seats;
        }

        public String getDuration() {
            long minutes = java.time.Duration.between(departureTime, arrivalTime).toMinutes();
            if (minutes < 0)
                minutes += 24 * 60;
            return String.format("%dh %02dm", minutes / 60, minutes % 60);
        }
    }

    public static class Seat {
        private String number;
        private boolean isBooked;

        public Seat(String number) {
            this.number = number;
            this.isBooked = false;
        }

        public String getNumber() {
            return number;
        }

        public boolean isBooked() {
            return isBooked;
        }

        public void setBooked(boolean booked) {
            isBooked = booked;
        }
    }

    public static class Passenger {
        private String name;
        private int age;
        private String gender;
        private String seatNumber;

        public Passenger(String name, int age, String gender, String seatNumber) {
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.seatNumber = seatNumber;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getGender() {
            return gender;
        }

        public String getSeatNumber() {
            return seatNumber;
        }
    }

    public static class Booking {
        private String bookingId;
        private String userMobile;
        private int busId;
        private String busName;
        private String route;
        private LocalDate journeyDate;
        private List<String> seatNumbers;
        private String email;
        private List<Passenger> passengers;
        private double totalAmount;
        private String status;

        public Booking(String bookingId, String userMobile, String email, int busId, String busName, String route,
                LocalDate journeyDate, List<String> seatNumbers, List<Passenger> passengers, double totalAmount) {
            this.bookingId = bookingId;
            this.userMobile = userMobile;
            this.email = email;
            this.busId = busId;
            this.busName = busName;
            this.route = route;
            this.journeyDate = journeyDate;
            this.seatNumbers = seatNumbers;
            this.passengers = passengers;
            this.totalAmount = totalAmount;
            this.status = "BOOKED";
        }

        public String getBookingId() {
            return bookingId;
        }

        public String getUserMobile() {
            return userMobile;
        }

        public int getBusId() {
            return busId;
        }

        public String getBusName() {
            return busName;
        }

        public String getRoute() {
            return route;
        }

        public LocalDate getJourneyDate() {
            return journeyDate;
        }

        public List<String> getSeatNumbers() {
            return seatNumbers;
        }

        public double getTotalAmount() {
            return totalAmount;
        }

        public String getStatus() {
            return status;
        }

        public String getEmail() {
            return email;
        }

        public List<Passenger> getPassengers() {
            return passengers;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}

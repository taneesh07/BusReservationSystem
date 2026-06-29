package BusReservationSystem;

import java.util.ArrayList;
import java.util.List;

public class ReservationSystem {
    private List<Bus> buses;
    private List<Passenger> passengers;

    public ReservationSystem() {
        this.buses = new ArrayList<>();
        this.passengers = new ArrayList<>();
        initializeBuses();
    }

    public List<Bus> getBuses() {
        return buses;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    private void initializeBuses() {
        buses.add(new Bus(101, 40, "New York", "Boston", 50.0));
        buses.add(new Bus(102, 30, "San Francisco", "Los Angeles", 45.0));
        buses.add(new Bus(103, 50, "Chicago", "Detroit", 35.0));
    }

    public void displayBuses() {
        System.out.println("\n=== Available Buses ===");
        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }

    public Bus findBus(int busId) {
        for (Bus bus : buses) {
            if (bus.getBusId() == busId) {
                return bus;
            }
        }
        return null;
    }

    public boolean bookTicket(String name, int age, int busId) {
        Bus bus = findBus(busId);
        if (bus == null) {
            System.out.println("Error: Bus not found.");
            return false;
        }

        if (bus.getAvailableSeats() > 0) {
            bus.bookSeat();
            Passenger passenger = new Passenger(name, age, busId);
            passengers.add(passenger);
            System.out.println("Booking Successful! Your Booking ID is: " + passenger.getBookingId());
            return true;
        } else {
            System.out.println("Error: Bus is full.");
            return false;
        }
    }

    public boolean cancelTicket(int bookingId) {
        Passenger passengerToRemove = null;
        for (Passenger p : passengers) {
            if (p.getBookingId() == bookingId) {
                passengerToRemove = p;
                break;
            }
        }

        if (passengerToRemove != null) {
            Bus bus = findBus(passengerToRemove.getBusId());
            if (bus != null) {
                bus.cancelSeat();
            }
            passengers.remove(passengerToRemove);
            System.out.println("Booking Cancelled Successfully.");
            return true;
        } else {
            System.out.println("Error: Booking ID not found.");
            return false;
        }
    }

    public void displayPassengers() {
        System.out.println("\n=== Passenger List ===");
        if (passengers.isEmpty()) {
            System.out.println("No bookings yet.");
        } else {
            for (Passenger p : passengers) {
                System.out.println(p);
            }
        }
    }
}

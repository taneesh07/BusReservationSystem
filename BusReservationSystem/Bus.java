package BusReservationSystem;

public class Bus {
    private int busId;
    private int capacity;
    private String source;
    private String destination;
    private double fare;
    private int bookedSeats;

    public Bus(int busId, int capacity, String source, String destination, double fare) {
        this.busId = busId;
        this.capacity = capacity;
        this.source = source;
        this.destination = destination;
        this.fare = fare;
        this.bookedSeats = 0;
    }

    public int getBusId() {
        return busId;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getFare() {
        return fare;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public void bookSeat() {
        if (bookedSeats < capacity) {
            bookedSeats++;
        }
    }

    public void cancelSeat() {
        if (bookedSeats > 0) {
            bookedSeats--;
        }
    }

    public int getAvailableSeats() {
        return capacity - bookedSeats;
    }

    @Override
    public String toString() {
        return String.format("Bus ID: %d | Route: %s -> %s | Fare: $%.2f | Seats: %d/%d", 
            busId, source, destination, fare, bookedSeats, capacity);
    }
}

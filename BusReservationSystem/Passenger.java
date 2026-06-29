package BusReservationSystem;

public class Passenger {
    private static int idCounter = 1;
    private int bookingId;
    private String name;
    private int age;
    private int busId;

    public Passenger(String name, int age, int busId) {
        this.bookingId = idCounter++;
        this.name = name;
        this.age = age;
        this.busId = busId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getBusId() {
        return busId;
    }

    @Override
    public String toString() {
        return String.format("Booking ID: %d | Name: %s | Age: %d | Bus ID: %d", 
            bookingId, name, age, busId);
    }
}

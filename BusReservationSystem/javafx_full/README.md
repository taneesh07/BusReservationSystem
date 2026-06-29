# Full JavaFX Bus Booking System

This is the complete, professional-grade Bus Booking System with all requested features.

## Features
- **Login & Signup**: Create new accounts or login with existing ones.
- **Dashboard**: Search buses across 30+ Indian cities.
- **Bus Results**: View available buses with timing and pricing.
- **Seat Selection**: Visual seat map (Green=Available, Grey=Booked, Orange=Selected).
- **Booking**: Enter passenger details and confirm booking.
- **My Bookings**: View history and cancel tickets.
- **Notifications**: Simulated SMS and Email alerts.

## How to Run

### Prerequisites
- JDK 8 or later.
- If using JDK 11+, you must have JavaFX SDK installed.

### Compile
Open terminal in `java project` folder:

**Java 8:**
```bash
javac BusReservationSystem/javafx_full/*.java
```

**Java 11+ (with JavaFX SDK):**
```bash
javac --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem/javafx_full/*.java
```

### Run
**Java 8:**
```bash
java BusReservationSystem.javafx_full.BusBookingApp
```

**Java 11+:**
```bash
java --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem.javafx_full.BusBookingApp
```

## Default Login
- **Mobile**: `9876543210`
- **Password**: `password`

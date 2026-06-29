# Bus Booking System - Full JavaFX Application

This is a complete, modern Bus Booking System built with JavaFX.

## Features
- **Login**: Use `9876543210` / `password` to login.
- **Search**: Search buses between Chennai, Bangalore, and Hyderabad.
- **Seat Selection**: Visual seat map to select seats.
- **Booking**: Enter passenger details and confirm booking.
- **My Bookings**: View and cancel your bookings.
- **SMS Simulation**: Console logs simulate SMS notifications.

## How to Run

### Prerequisites
- JDK 8 or later.
- If using JDK 11+, you must have JavaFX SDK installed.

### Compile
Open terminal in `java project` folder:

**Java 8:**
```bash
javac BusReservationSystem/javafx_ui/*.java
```

**Java 11+ (with JavaFX SDK):**
```bash
javac --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem/javafx_ui/*.java
```

### Run
**Java 8:**
```bash
java BusReservationSystem.javafx_ui.BusReservationApp
```

**Java 11+:**
```bash
java --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem.javafx_ui.BusReservationApp
```

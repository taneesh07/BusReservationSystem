# How to Run the Modern Bus Booking UI

## Prerequisites
- Java Development Kit (JDK) installed (Java 8 or later).
- If using Java 11 or later, you must have the JavaFX SDK downloaded and extracted.

## Option 1: Using an IDE (IntelliJ, Eclipse, VS Code)
1.  Open the project in your IDE.
2.  Navigate to `BusReservationSystem/modern_ui/ModernBusApp.java`.
3.  Right-click the file and select **Run 'ModernBusApp.main()'**.
    - *Note for Java 11+*: You may need to add VM options if JavaFX is not on the classpath by default:
      `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml`

## Option 2: Command Line

### Step 1: Compile
Open your terminal in the `java project` folder (the parent of `BusReservationSystem`).

**For Java 8:**
```cmd
javac BusReservationSystem/modern_ui/ModernBusApp.java
```

**For Java 11+ (with JavaFX SDK):**
Replace `/path/to/javafx-sdk/lib` with your actual path.
```cmd
javac --module-path "C:/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem/modern_ui/ModernBusApp.java
```

### Step 2: Run
**For Java 8:**
```cmd
java BusReservationSystem.modern_ui.ModernBusApp
```

**For Java 11+:**
```cmd
java --module-path "C:/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml BusReservationSystem.modern_ui.ModernBusApp
```

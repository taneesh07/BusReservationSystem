package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.model.Booking;
import com.srm.busconnect.model.Bus;
import com.srm.busconnect.model.Passenger;
import com.srm.busconnect.model.User;
import com.srm.busconnect.service.AuthService;
import com.srm.busconnect.service.BookingService;
import com.srm.busconnect.util.AlertHelper;
import com.srm.busconnect.util.SearchContext;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import java.util.List;

public class PassengerController {

    @FXML
    private TextField nameField;
    @FXML
    private TextField ageField;
    @FXML
    private ComboBox<String> genderCombo;
    @FXML
    private TextField emailField;
    @FXML
    private TextField mobileField;
    @FXML
    private TextField idNumberField;

    @FXML
    private Label busNameLabel;
    @FXML
    private Label routeLabel;
    @FXML
    private Label seatsLabel;
    @FXML
    private Label totalLabel;

    private SearchContext context = SearchContext.getInstance();
    private BookingService bookingService = new BookingService();

    @FXML
    public void initialize() {
        Bus bus = context.getSelectedBus();
        List<Integer> seats = context.getSelectedSeatNumbers();

        busNameLabel.setText(bus.getBusName());
        routeLabel.setText(bus.getSource() + " -> " + bus.getDestination());
        seatsLabel.setText(seats.toString());
        totalLabel.setText("₹" + (bus.getPrice() * seats.size()));

        genderCombo.getItems().addAll("Male", "Female", "Other");

        // Pre-fill user data if available
        User user = AuthService.getCurrentUser();
        if (user != null) {
            emailField.setText(user.getEmail());
            mobileField.setText(user.getMobile());
            nameField.setText(user.getFullName());
        }
    }

    @FXML
    public void handleConfirmBooking() {
        if (!validateForm())
            return;

        Bus bus = context.getSelectedBus();
        List<Integer> seats = context.getSelectedSeatNumbers();
        User user = AuthService.getCurrentUser();

        // Create Passenger Object (For simplicity taking primary passenger details)
        // In a real app, we would loop for each seat.
        List<Passenger> passengers = new ArrayList<>();
        passengers.add(new Passenger(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                genderCombo.getValue(),
                "ID Card",
                idNumberField.getText()));

        Booking booking = bookingService.createBooking(user, bus, seats, passengers);

        if (booking != null) {
            String msg = "Booking ID: " + booking.getBookingId() + "\n" +
                    "Seats: " + seats + "\n" +
                    "Amount Paid: ₹" + booking.getTotalAmount() + "\n" +
                    "SMS sent to " + mobileField.getText();

            AlertHelper.showAlert(Alert.AlertType.INFORMATION, nameField.getScene().getWindow(), "Booking Successful!",
                    msg);

            // clear context and go home
            // context.clear(); // Keeping user logged in though
            Main.setRoot("DashboardView");
        } else {
            AlertHelper.showAlert(Alert.AlertType.ERROR, nameField.getScene().getWindow(), "Error", "Booking Failed.");
        }
    }

    private boolean validateForm() {
        if (nameField.getText().isEmpty() || ageField.getText().isEmpty() ||
                genderCombo.getValue() == null || emailField.getText().isEmpty() ||
                mobileField.getText().isEmpty() || idNumberField.getText().isEmpty()) {

            AlertHelper.showAlert(Alert.AlertType.ERROR, nameField.getScene().getWindow(), "Form Error",
                    "All fields are required.");
            return false;
        }
        try {
            Integer.parseInt(ageField.getText());
        } catch (NumberFormatException e) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, nameField.getScene().getWindow(), "Form Error",
                    "Age must be a number.");
            return false;
        }
        return true;
    }
}

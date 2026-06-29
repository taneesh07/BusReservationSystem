package com.srm.busconnect.controller;

import com.srm.busconnect.model.Booking;
import com.srm.busconnect.model.User;
import com.srm.busconnect.service.AuthService;
import com.srm.busconnect.service.BookingService;
import com.srm.busconnect.util.AlertHelper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class MyBookingsController {

    @FXML
    private TableView<Booking> bookingsTable;
    @FXML
    private TableColumn<Booking, String> idColumn;
    @FXML
    private TableColumn<Booking, String> busColumn;
    @FXML
    private TableColumn<Booking, String> routeColumn;
    @FXML
    private TableColumn<Booking, String> dateColumn;
    @FXML
    private TableColumn<Booking, String> seatsColumn;
    @FXML
    private TableColumn<Booking, Double> amountColumn;
    @FXML
    private TableColumn<Booking, String> statusColumn;

    private BookingService bookingService = new BookingService();

    @FXML
    public void initialize() {
        setupColumns();
        loadBookings();
    }

    private void setupColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

        busColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getBus().getBusName()));

        routeColumn.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getBus().getSource() + " -> " + cellData.getValue().getBus().getDestination()));

        dateColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getBus()
                .getDepartureTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))));

        seatsColumn.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getSeatNumbers().toString()));

        amountColumn.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadBookings() {
        User user = AuthService.getCurrentUser();
        if (user != null) {
            bookingsTable.setItems(FXCollections.observableArrayList(bookingService.getUserBookings(user)));
        }
    }

    @FXML
    public void handleCancelTicket() {
        Booking selected = bookingsTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertHelper.showAlert(Alert.AlertType.WARNING, bookingsTable.getScene().getWindow(), "No Selection",
                    "Please select a ticket to cancel.");
            return;
        }

        if (selected.getStatus() == Booking.BookingStatus.CANCELLED) {
            AlertHelper.showAlert(Alert.AlertType.WARNING, bookingsTable.getScene().getWindow(), "Error",
                    "This ticket is already cancelled.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Cancellation");
        alert.setContentText("Are you sure you want to cancel Ticket: " + selected.getBookingId() + "?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            bookingService.cancelBooking(selected.getBookingId());
            loadBookings(); // Refresh table
            AlertHelper.showAlert(Alert.AlertType.INFORMATION, bookingsTable.getScene().getWindow(), "Cancelled",
                    "Ticket cancelled successfully. Refund initiated.");
        }
    }
}

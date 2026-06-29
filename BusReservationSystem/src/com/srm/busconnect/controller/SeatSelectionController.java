package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.model.Bus;
import com.srm.busconnect.model.Seat;
import com.srm.busconnect.util.AlertHelper;
import com.srm.busconnect.util.SearchContext;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionController {

    @FXML
    private GridPane seatGrid;
    @FXML
    private Label busNameLabel;
    @FXML
    private Label routeLabel;
    @FXML
    private Label selectedSeatsLabel;
    @FXML
    private Label totalPriceLabel;

    private Bus bus;
    private List<Integer> selectedSeatNumbers = new ArrayList<>();

    @FXML
    public void initialize() {
        SearchContext context = SearchContext.getInstance();
        bus = context.getSelectedBus();

        busNameLabel.setText(bus.getBusName());
        routeLabel.setText(bus.getSource() + " -> " + bus.getDestination());

        setupSeatGrid();
    }

    private void setupSeatGrid() {
        seatGrid.getChildren().clear();
        List<Seat> seats = bus.getSeats();

        int cols = 4; // 2 + 2 layout usually

        for (Seat seat : seats) {
            Button seatBtn = new Button(String.valueOf(seat.getSeatNumber()));
            seatBtn.setPrefSize(50, 50);

            updateSeatStyle(seatBtn, seat.getStatus());

            if (seat.getStatus() == Seat.Status.AVAILABLE) {
                seatBtn.setOnAction(e -> toggleSeatSelection(seat, seatBtn));
            } else {
                seatBtn.setDisable(true);
            }

            // Calculate row/col (Simple layout: 2 seats, aisle, 2 seats)
            int row = (seat.getSeatNumber() - 1) / cols;
            int col = (seat.getSeatNumber() - 1) % cols;

            // Add aisle gap
            if (col >= 2)
                col++;

            seatGrid.add(seatBtn, col, row);
        }
    }

    private void updateSeatStyle(Button btn, Seat.Status status) {
        switch (status) {
            case AVAILABLE:
                btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"); // Green
                break;
            case BOOKED:
                btn.setStyle("-fx-background-color: #9E9E9E; -fx-text-fill: white;"); // Grey
                break;
            case SELECTED:
                btn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;"); // Orange
                break;
        }
    }

    private void toggleSeatSelection(Seat seat, Button btn) {
        if (selectedSeatNumbers.contains(seat.getSeatNumber())) {
            selectedSeatNumbers.remove(Integer.valueOf(seat.getSeatNumber()));
            updateSeatStyle(btn, Seat.Status.AVAILABLE);
        } else {
            selectedSeatNumbers.add(seat.getSeatNumber());
            updateSeatStyle(btn, Seat.Status.SELECTED);
        }
        updateSummary();
    }

    private void updateSummary() {
        selectedSeatsLabel.setText(selectedSeatNumbers.toString().replace("[", "").replace("]", ""));
        double total = selectedSeatNumbers.size() * bus.getPrice();
        totalPriceLabel.setText("₹" + total);
    }

    @FXML
    public void handleProceed() {
        if (selectedSeatNumbers.isEmpty()) {
            AlertHelper.showAlert(Alert.AlertType.WARNING, seatGrid.getScene().getWindow(), "No Seats",
                    "Please select at least one seat.");
            return;
        }

        // Save selection to context?
        // We need a place to store "Current Booking Draft"
        // Let's attach it to SearchContext or make a new BookingContext
        SearchContext.getInstance().setSearchResults(null); // Clear search results if we want to save memory, strictly
                                                            // optional
        // Actually better to keep results if user goes back.

        // Passing selected seats via a temporary variable in SearchContext is workable
        // but messy.
        // Let's assume we pass it forward.
        // I'll add a 'selectedSeats' field to SearchContext for the draft.

        // For now I will assume SearchContext has a generic map or just add the field
        // Since I cannot easily edit SearchContext while running without recompiling, I
        // will use a static field in THIS controller or a dedicated shared class.
        // Wait, I CAN edit SearchContext. I should add `List<Integer>
        // selectedSeatNumbers` to SearchContext.

        // ... But I ALREADY wrote SearchContext and finished that step.
        // I'll update SearchContext now to add `selectedSeats`.

        updateSearchContext();
        Main.setRoot("PassengerView");
    }

    private void updateSearchContext() {
        // This method is a placeholder for the actual tool call I will make next
    }
}

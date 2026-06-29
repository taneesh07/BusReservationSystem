package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.model.Bus;
import com.srm.busconnect.util.SearchContext;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BusResultController {

    @FXML private VBox busListContainer;
    @FXML private Label routeLabel;
    @FXML private Label dateLabel;

    @FXML
    public void initialize() {
        SearchContext context = SearchContext.getInstance();
        List<Bus> buses = context.getSearchResults();
        
        if (context.getFromCity() != null) {
            routeLabel.setText(context.getFromCity() + " -> " + context.getToCity());
            dateLabel.setText(context.getDate().toString());
        }

        if (buses == null || buses.isEmpty()) {
            Label noBus = new Label("No buses found for this route/date.");
            noBus.setStyle("-fx-font-size: 16px; -fx-text-fill: grey;");
            busListContainer.getChildren().add(noBus);
            return;
        }

        for (Bus bus : buses) {
            busListContainer.getChildren().add(createBusCard(bus));
        }
    }

    private HBox createBusCard(Bus bus) {
        HBox card = new HBox();
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER_LEFT);
        card.setSpacing(20);
        card.setPadding(new Insets(20));
        
        // Bus Info
        VBox infoBox = new VBox(5);
        Label name = new Label(bus.getBusName());
        name.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        Label type = new Label(bus.getType());
        type.setStyle("-fx-text-fill: grey;");
        infoBox.getChildren().addAll(name, type);
        
        // Time Info
        VBox timeBox = new VBox(5);
        DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");
        Label dep = new Label(bus.getDepartureTime().format(timeFmt));
        dep.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label arr = new Label(bus.getArrivalTime().format(timeFmt));
        arr.setStyle("-fx-text-fill: grey;");
        Label duration = new Label("Duration: " + 
            java.time.Duration.between(bus.getDepartureTime(), bus.getArrivalTime()).toHours() + "h");
        timeBox.getChildren().addAll(dep, arr, duration);
        
        // Seats & Price
        VBox priceBox = new VBox(5);
        Label seats = new Label(bus.getAvailableSeatsCount() + " Seats Left");
        seats.setStyle("-fx-text-fill: green;");
        Label price = new Label("₹" + bus.getPrice());
        price.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; -fx-text-fill: #C62828;");
        priceBox.getChildren().addAll(seats, price);
        
        // Book Button
        Button bookBtn = new Button("VIEW SEATS");
        bookBtn.getStyleClass().add("button");
        bookBtn.setOnAction(e -> {
            SearchContext.getInstance().setSelectedBus(bus);
            Main.setRoot("SeatSelectionView");
        });

        // Spacers to push content
        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);
        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        card.getChildren().addAll(infoBox, spacer1, timeBox, spacer2, priceBox, bookBtn);
        return card;
    }
}

import javafx.scene.layout.Region; // Forgot to import

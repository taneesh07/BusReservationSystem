package BusReservationSystem.modern_ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;

public class ModernBusApp extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("SRM BusConnect - Modern Booking");

        showHomePage();
    }

    // --- HOME PAGE ---
    private void showHomePage() {
        BorderPane root = new BorderPane();
        root.setTop(createNavbar());

        // Hero Section with Search Widget
        VBox heroSection = new VBox(30);
        heroSection.getStyleClass().add("hero-section");
        heroSection.setAlignment(Pos.CENTER);

        Text heroTitle = new Text("Travel with Comfort & Safety");
        heroTitle.setFill(Color.WHITE);
        heroTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));

        // Search Card
        VBox searchCard = new VBox(15);
        searchCard.getStyleClass().add("search-card");

        // Row 1: Inputs
        HBox inputsRow = new HBox(20);
        inputsRow.setAlignment(Pos.CENTER_LEFT);

        // From
        VBox fromBox = createInputGroup("From", "Enter Source City");
        // To
        VBox toBox = createInputGroup("To", "Enter Destination");
        // Date
        VBox dateBox = new VBox(5);
        Label dateLabel = new Label("Journey Date");
        dateLabel.getStyleClass().add("label-field");
        DatePicker datePicker = new DatePicker(LocalDate.now());
        datePicker.getStyleClass().add("text-field-custom");
        datePicker.setPrefWidth(200);
        dateBox.getChildren().addAll(dateLabel, datePicker);

        inputsRow.getChildren().addAll(fromBox, toBox, dateBox);

        // Row 2: Search Button
        Button searchBtn = new Button("SEARCH BUSES");
        searchBtn.getStyleClass().add("button-search");
        searchBtn.setMaxWidth(Double.MAX_VALUE);
        searchBtn.setOnAction(e -> showResultsPage()); // Navigate to results

        searchCard.getChildren().addAll(inputsRow, new Separator(), searchBtn);

        heroSection.getChildren().addAll(heroTitle, searchCard);
        root.setCenter(heroSection);

        // Offers Section (Bottom)
        VBox offersSection = new VBox(10);
        offersSection.setPadding(new Insets(20));
        offersSection.setStyle("-fx-background-color: #F5F5F5;");
        Text offersTitle = new Text("Exclusive Offers");
        offersTitle.getStyleClass().add("section-title");

        HBox offersGrid = new HBox(20);
        offersGrid.getChildren().addAll(
                createOfferCard("SAVE500", "Save up to ₹500 on first booking"),
                createOfferCard("SUMMER", "20% OFF on AC Buses"),
                createOfferCard("RETURN", "Free cancellation on return trips"));

        offersSection.getChildren().addAll(offersTitle, offersGrid);
        root.setBottom(offersSection);

        Scene scene = new Scene(root, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // --- RESULTS PAGE ---
    private void showResultsPage() {
        BorderPane root = new BorderPane();
        root.setTop(createNavbar());

        HBox mainContent = new HBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #F5F5F5;");

        // Left: Filters
        VBox filters = createFilterSidebar();

        // Right: Results
        VBox resultsList = new VBox(15);
        HBox.setHgrow(resultsList, Priority.ALWAYS);

        // Header for results
        HBox resultsHeader = new HBox(10);
        Text title = new Text("Buses from Chennai to Bangalore");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        resultsHeader.getChildren().add(title);

        // Dummy Bus Cards
        resultsList.getChildren().add(resultsHeader);
        resultsList.getChildren()
                .add(createBusCard("IntrCity SmartBus", "AC Sleeper (2+1)", "22:00", "06:00", "08h 00m", 850, 4.5));
        resultsList.getChildren()
                .add(createBusCard("SRM Transports", "Non-AC Seater", "20:30", "04:30", "08h 00m", 550, 3.8));
        resultsList.getChildren()
                .add(createBusCard("KPN Travels", "Volvo Multi-Axle AC", "23:15", "07:00", "07h 45m", 1100, 4.2));

        mainContent.getChildren().addAll(filters, resultsList);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    // --- COMPONENTS ---

    private HBox createNavbar() {
        HBox navbar = new HBox(20);
        navbar.getStyleClass().add("navbar");
        navbar.setAlignment(Pos.CENTER_LEFT);

        Text logo = new Text("SRM BusConnect");
        logo.setFill(Color.WHITE);
        logo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        logo.setOnMouseClicked(e -> showHomePage()); // Click logo to go home

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label home = new Label("Home");
        home.getStyleClass().add("nav-link");
        home.setOnMouseClicked(e -> showHomePage());

        Label bookings = new Label("My Bookings");
        bookings.getStyleClass().add("nav-link");
        Label help = new Label("Help");
        help.getStyleClass().add("nav-link");

        Button loginBtn = new Button("Login / Sign Up");
        loginBtn.setStyle(
                "-fx-background-color: white; -fx-text-fill: #C62828; -fx-font-weight: bold; -fx-cursor: hand;");

        navbar.getChildren().addAll(logo, spacer, home, bookings, help, loginBtn);
        return navbar;
    }

    private VBox createInputGroup(String labelText, String placeholder) {
        VBox box = new VBox(5);
        Label label = new Label(labelText);
        label.getStyleClass().add("label-field");
        TextField field = new TextField();
        field.setPromptText(placeholder);
        field.getStyleClass().add("text-field-custom");
        field.setPrefWidth(250);
        box.getChildren().addAll(label, field);
        return box;
    }

    private VBox createFilterSidebar() {
        VBox box = new VBox(15);
        box.getStyleClass().add("filter-pane");
        box.setPrefWidth(250);
        box.setMinWidth(250);

        Text title = new Text("Filters");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        VBox typeFilter = new VBox(10);
        typeFilter.getChildren().addAll(
                new Label("Bus Type"),
                new CheckBox("AC"),
                new CheckBox("Non-AC"),
                new CheckBox("Sleeper"),
                new CheckBox("Seater"));

        VBox timeFilter = new VBox(10);
        timeFilter.getChildren().addAll(
                new Label("Departure Time"),
                new CheckBox("Before 6 AM"),
                new CheckBox("6 AM - 12 PM"),
                new CheckBox("12 PM - 6 PM"),
                new CheckBox("After 6 PM"));

        box.getChildren().addAll(title, new Separator(), typeFilter, new Separator(), timeFilter);
        return box;
    }

    private HBox createBusCard(String name, String type, String depTime, String arrTime, String duration, double price,
            double rating) {
        HBox card = new HBox(20);
        card.getStyleClass().add("bus-card");
        card.setAlignment(Pos.CENTER_LEFT);

        // Left: Bus Info
        VBox infoBox = new VBox(5);
        Text busName = new Text(name);
        busName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        Text busType = new Text(type);
        busType.setFill(Color.GRAY);

        HBox ratingBox = new HBox(5);
        Label ratingLbl = new Label("★ " + rating);
        ratingLbl.setStyle(
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 2 5; -fx-background-radius: 3;");
        ratingBox.getChildren().add(ratingLbl);

        infoBox.getChildren().addAll(busName, busType, ratingBox);
        infoBox.setPrefWidth(200);

        // Middle: Timing
        HBox timingBox = new HBox(15);
        timingBox.setAlignment(Pos.CENTER);

        VBox depBox = new VBox(2, new Text(depTime), new Text("Chennai"));
        VBox arrBox = new VBox(2, new Text(arrTime), new Text("Bangalore"));
        VBox durBox = new VBox(2, new Text("--- " + duration + " ---"));
        durBox.setAlignment(Pos.CENTER);

        timingBox.getChildren().addAll(depBox, durBox, arrBox);
        HBox.setHgrow(timingBox, Priority.ALWAYS);

        // Right: Price & Action
        VBox actionBox = new VBox(10);
        actionBox.setAlignment(Pos.CENTER_RIGHT);

        Text priceText = new Text("₹" + price);
        priceText.getStyleClass().add("price-text");

        Button viewSeatsBtn = new Button("View Seats");
        viewSeatsBtn.getStyleClass().add("button-view-seats");

        Text seatsLeft = new Text("12 Seats Left");
        seatsLeft.setFont(Font.font(12));
        seatsLeft.setFill(Color.GRAY);

        actionBox.getChildren().addAll(priceText, viewSeatsBtn, seatsLeft);

        card.getChildren().addAll(infoBox, timingBox, actionBox);
        return card;
    }

    private VBox createOfferCard(String code, String desc) {
        VBox card = new VBox(10);
        card.setStyle(
                "-fx-background-color: white; -fx-padding: 15; -fx-background-radius: 8; -fx-border-color: #E0E0E0;");
        card.setPrefWidth(200);

        Text codeText = new Text(code);
        codeText.setStyle("-fx-font-weight: bold; -fx-fill: #C62828;");

        Text descText = new Text(desc);
        descText.setWrappingWidth(180);

        card.getChildren().addAll(codeText, descText);
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

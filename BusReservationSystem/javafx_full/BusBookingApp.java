package BusReservationSystem.javafx_full;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BusBookingApp extends Application {

    private Stage primaryStage;
    private DataStore dataStore = DataStore.getInstance();
    private BorderPane mainLayout;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("SRM BusConnect - Professional Booking System");
        showLoginScreen();
    }

    // ==========================================
    // 1. LOGIN & SIGNUP
    // ==========================================
    private void showLoginScreen() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #C62828, #FF9800);");

        VBox card = new VBox(15);
        card.getStyleClass().add("card");
        card.setMaxWidth(400);
        card.setAlignment(Pos.CENTER);

        Text title = new Text("SRM BusConnect");
        title.getStyleClass().add("title-text");

        TextField mobileField = new TextField();
        mobileField.setPromptText("Mobile Number");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().add("button-primary");
        loginBtn.setMaxWidth(Double.MAX_VALUE);

        Hyperlink signUpLink = new Hyperlink("New User? Sign Up");
        signUpLink.setOnAction(e -> showSignupScreen());

        Hyperlink forgotPassLink = new Hyperlink("Forgot Password?");

        Button googleBtn = new Button("Continue with Google");
        googleBtn.setStyle("-fx-background-color: white; -fx-text-fill: black; -fx-border-color: #ddd;");
        googleBtn.setMaxWidth(Double.MAX_VALUE);

        loginBtn.setOnAction(e -> {
            if (dataStore.validateLogin(mobileField.getText(), passField.getText())) {
                showDashboard();
            } else {
                new Alert(Alert.AlertType.ERROR, "Invalid Credentials").show();
            }
        });

        card.getChildren().addAll(title, new Label("Login to continue"), mobileField, passField, loginBtn,
                new HBox(10, signUpLink, forgotPassLink), new Separator(), googleBtn);
        root.getChildren().add(card);
        setScene(new Scene(root, 1000, 700));
    }

    private void showSignupScreen() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #C62828, #FF9800);");

        VBox card = new VBox(15);
        card.getStyleClass().add("card");
        card.setMaxWidth(400);
        card.setAlignment(Pos.CENTER);

        Text title = new Text("Create Account");
        title.getStyleClass().add("title-text");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");
        TextField mobileField = new TextField();
        mobileField.setPromptText("Mobile Number");
        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        PasswordField confirmPassField = new PasswordField();
        confirmPassField.setPromptText("Confirm Password");

        Button registerBtn = new Button("Create Account");
        registerBtn.getStyleClass().add("button-accent");
        registerBtn.setMaxWidth(Double.MAX_VALUE);

        Hyperlink loginLink = new Hyperlink("Already have an account? Login");
        loginLink.setOnAction(e -> showLoginScreen());

        registerBtn.setOnAction(e -> {
            if (!passField.getText().equals(confirmPassField.getText())) {
                new Alert(Alert.AlertType.ERROR, "Passwords do not match").show();
                return;
            }
            if (dataStore.registerUser(nameField.getText(), mobileField.getText(), emailField.getText(),
                    passField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Account Created! Please Login.").show();
                showLoginScreen();
            } else {
                new Alert(Alert.AlertType.ERROR, "User already exists with this mobile.").show();
            }
        });

        card.getChildren().addAll(title, nameField, mobileField, emailField, passField, confirmPassField, registerBtn,
                loginLink);
        root.getChildren().add(card);
        setScene(new Scene(root, 1000, 700));
    }

    // ==========================================
    // 2. DASHBOARD
    // ==========================================
    private void showDashboard() {
        mainLayout = new BorderPane();
        mainLayout.setTop(createNavbar());

        VBox content = new VBox(30);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(50));
        content.setStyle("-fx-background-color: #F5F5F5;");

        Text heroText = new Text("Where do you want to go?");
        heroText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));

        // Search Card
        HBox searchCard = new HBox(15);
        searchCard.getStyleClass().add("card");
        searchCard.setAlignment(Pos.CENTER);
        searchCard.setMaxWidth(1000);

        ComboBox<String> fromCombo = new ComboBox<>();
        fromCombo.getItems().addAll(dataStore.getCities());
        fromCombo.setPromptText("From City");
        fromCombo.setPrefWidth(180);

        ComboBox<String> toCombo = new ComboBox<>();
        toCombo.getItems().addAll(dataStore.getCities());
        toCombo.setPromptText("To City");
        toCombo.setPrefWidth(180);

        DatePicker datePicker = new DatePicker(LocalDate.now());
        datePicker.setPrefWidth(150);

        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Any", "AC", "Non-AC", "Sleeper", "Seater");
        typeCombo.getSelectionModel().selectFirst();
        typeCombo.setPrefWidth(100);

        Button searchBtn = new Button("Search Buses");
        searchBtn.getStyleClass().add("button-accent");
        searchBtn.setPrefWidth(150);

        searchBtn.setOnAction(e -> {
            if (fromCombo.getValue() != null && toCombo.getValue() != null && datePicker.getValue() != null) {
                showBusList(fromCombo.getValue(), toCombo.getValue(), datePicker.getValue());
            } else {
                new Alert(Alert.AlertType.WARNING, "Please select From, To and Date").show();
            }
        });

        searchCard.getChildren().addAll(
                new VBox(5, new Label("From"), fromCombo),
                new VBox(5, new Label("To"), toCombo),
                new VBox(5, new Label("Date"), datePicker),
                new VBox(5, new Label("Type"), typeCombo),
                new VBox(5, new Label(""), searchBtn) // Spacer for alignment
        );

        content.getChildren().addAll(heroText, searchCard);
        mainLayout.setCenter(content);
        setScene(new Scene(mainLayout, 1200, 800));
    }

    // ==========================================
    // 3. BUS RESULTS
    // ==========================================
    private void showBusList(String from, String to, LocalDate date) {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: #F5F5F5;");

        HBox header = new HBox(10);
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showDashboard());
        Text title = new Text(from + " ➔ " + to);
        title.getStyleClass().add("title-text");
        header.getChildren().addAll(backBtn, title);

        List<Models.Bus> buses = dataStore.searchBuses(from, to);

        ScrollPane scrollPane = new ScrollPane();
        VBox list = new VBox(15);
        list.setPadding(new Insets(10));

        if (buses.isEmpty()) {
            list.getChildren().add(new Label("No buses found. Try Chennai -> Bangalore."));
        } else {
            for (Models.Bus bus : buses) {
                list.getChildren().add(createBusCard(bus, date));
            }
        }

        scrollPane.setContent(list);
        scrollPane.setFitToWidth(true);

        content.getChildren().addAll(header, scrollPane);
        mainLayout.setCenter(content);
    }

    private HBox createBusCard(Models.Bus bus, LocalDate date) {
        HBox card = new HBox(20);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER_LEFT);

        VBox info = new VBox(5);
        Text name = new Text(bus.getName());
        name.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        Text type = new Text(bus.getType());
        type.setFill(Color.GRAY);
        info.getChildren().addAll(name, type);
        info.setPrefWidth(250);

        VBox time = new VBox(5);
        time.setAlignment(Pos.CENTER);
        Text timing = new Text(bus.getDepartureTime() + " ➔ " + bus.getArrivalTime());
        timing.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        Text dur = new Text(bus.getDuration());
        time.getChildren().addAll(timing, dur);
        HBox.setHgrow(time, Priority.ALWAYS);

        VBox priceBox = new VBox(10);
        priceBox.setAlignment(Pos.CENTER_RIGHT);
        Text price = new Text("₹" + bus.getPrice());
        price.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        Button viewBtn = new Button("View Seats");
        viewBtn.getStyleClass().add("button-primary");
        viewBtn.setOnAction(e -> showSeatSelection(bus, date));

        priceBox.getChildren().addAll(price, viewBtn);

        card.getChildren().addAll(info, time, priceBox);
        return card;
    }

    // ==========================================
    // 4. SEAT SELECTION
    // ==========================================
    private void showSeatSelection(Models.Bus bus, LocalDate date) {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: #F5F5F5;");

        HBox header = new HBox(20);
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showBusList(bus.getSource(), bus.getDestination(), date));
        Text title = new Text("Select Seats - " + bus.getName());
        title.getStyleClass().add("title-text");
        header.getChildren().addAll(backBtn, title);

        HBox mainContainer = new HBox(30);

        // Seat Map
        GridPane seatGrid = new GridPane();
        seatGrid.setHgap(10);
        seatGrid.setVgap(10);
        seatGrid.setPadding(new Insets(20));
        seatGrid.getStyleClass().add("card");

        List<String> selectedSeats = new ArrayList<>();
        Label totalPriceLabel = new Label("Total: ₹0.0");
        totalPriceLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        Button proceedBtn = new Button("Proceed to Passenger Details");
        proceedBtn.getStyleClass().add("button-accent");
        proceedBtn.setDisable(true);

        int col = 0;
        int row = 0;
        for (Models.Seat seat : bus.getSeats()) {
            ToggleButton seatBtn = new ToggleButton(seat.getNumber());
            seatBtn.setPrefSize(40, 40);

            if (seat.isBooked()) {
                seatBtn.getStyleClass().add("seat-booked");
                seatBtn.setDisable(true);
            } else {
                seatBtn.getStyleClass().add("seat-available");
                seatBtn.setOnAction(e -> {
                    if (seatBtn.isSelected()) {
                        seatBtn.getStyleClass().add("seat-selected");
                        selectedSeats.add(seat.getNumber());
                    } else {
                        seatBtn.getStyleClass().remove("seat-selected");
                        selectedSeats.remove(seat.getNumber());
                    }

                    double total = selectedSeats.size() * bus.getPrice();
                    totalPriceLabel.setText("Total: ₹" + total);
                    proceedBtn.setDisable(selectedSeats.isEmpty());
                });
            }

            seatGrid.add(seatBtn, col, row);
            col++;
            if (col > 3) { // 2+2 layout
                col = 0;
                row++;
            }
        }

        // Summary
        VBox summary = new VBox(20);
        summary.getStyleClass().add("card");
        summary.setPrefWidth(300);
        summary.getChildren().addAll(
                new Label("Boarding: " + bus.getSource()),
                new Label("Dropping: " + bus.getDestination()),
                new Separator(),
                new Label("Price per seat: ₹" + bus.getPrice()),
                totalPriceLabel,
                proceedBtn);

        proceedBtn.setOnAction(e -> showPassengerDetails(bus, date, selectedSeats));

        mainContainer.getChildren().addAll(seatGrid, summary);
        content.getChildren().addAll(header, mainContainer);
        mainLayout.setCenter(content);
    }

    // ==========================================
    // 5. PASSENGER DETAILS & BOOKING
    // ==========================================
    private void showPassengerDetails(Models.Bus bus, LocalDate date, List<String> seats) {
        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));

        VBox form = new VBox(15);
        form.getStyleClass().add("card");
        form.setMaxWidth(600);

        Text title = new Text("Passenger Details");
        title.getStyleClass().add("title-text");

        TextField nameField = new TextField();
        nameField.setPromptText("Passenger Name");
        TextField ageField = new TextField();
        ageField.setPromptText("Age");
        ComboBox<String> genderBox = new ComboBox<>();
        genderBox.getItems().addAll("Male", "Female", "Other");
        genderBox.setPromptText("Gender");
        TextField emailField = new TextField();
        emailField.setPromptText("Email ID");
        TextField mobileField = new TextField();
        mobileField.setPromptText("Mobile Number");

        // Pre-fill if user logged in
        if (dataStore.getCurrentUser() != null) {
            nameField.setText(dataStore.getCurrentUser().getName());
            mobileField.setText(dataStore.getCurrentUser().getMobile());
            emailField.setText(dataStore.getCurrentUser().getEmail());
        }

        Label summaryLbl = new Label(
                "Bus: " + bus.getName() + "\nSeats: " + seats + "\nTotal Fare: ₹" + (seats.size() * bus.getPrice()));
        summaryLbl.setStyle("-fx-font-weight: bold;");

        Button confirmBtn = new Button("Confirm Booking");
        confirmBtn.getStyleClass().add("button-accent");
        confirmBtn.setMaxWidth(Double.MAX_VALUE);

        confirmBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || mobileField.getText().isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Please fill all details").show();
                return;
            }

            String bookingId = "PNR" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            Models.Booking booking = new Models.Booking(
                    bookingId, dataStore.getCurrentUser().getMobile(), bus.getId(), bus.getName(),
                    bus.getSource() + "-" + bus.getDestination(), date, seats, seats.size() * bus.getPrice());

            dataStore.addBooking(booking);

            // Simulated Notifications
            System.out.println("SMS sent to " + mobileField.getText() + ": Booking Confirmed! PNR: " + bookingId);
            System.out.println("Email sent to " + emailField.getText() + ": Ticket attached.");

            Alert success = new Alert(Alert.AlertType.INFORMATION, "Ticket Booked Successfully!\nSMS & Email Sent.");
            success.showAndWait();
            showMyBookings();
        });

        form.getChildren().addAll(title, summaryLbl, new Separator(),
                new Label("Name"), nameField,
                new Label("Age"), ageField,
                new Label("Gender"), genderBox,
                new Label("Email"), emailField,
                new Label("Mobile"), mobileField,
                confirmBtn);

        content.getChildren().add(form);
        mainLayout.setCenter(content);
    }

    // ==========================================
    // 6. MY BOOKINGS
    // ==========================================
    private void showMyBookings() {
        mainLayout = new BorderPane();
        mainLayout.setTop(createNavbar());

        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        Text title = new Text("My Bookings");
        title.getStyleClass().add("title-text");
        content.getChildren().add(title);

        List<Models.Booking> bookings = dataStore.getUserBookings();

        if (bookings.isEmpty()) {
            content.getChildren().add(new Label("No bookings found."));
        } else {
            ScrollPane scroll = new ScrollPane();
            VBox list = new VBox(15);

            for (Models.Booking b : bookings) {
                HBox card = new HBox(20);
                card.getStyleClass().add("card");
                card.setAlignment(Pos.CENTER_LEFT);

                VBox info = new VBox(5);
                info.getChildren().addAll(
                        new Text("PNR: " + b.getBookingId()),
                        new Text(b.getBusName()),
                        new Text(b.getRoute()));
                info.setPrefWidth(300);

                VBox details = new VBox(5);
                details.getChildren().addAll(
                        new Label("Date: " + b.getJourneyDate()),
                        new Label("Seats: " + b.getSeatNumbers()),
                        new Label("Amount: ₹" + b.getTotalAmount()));

                VBox statusBox = new VBox(10);
                Label statusLbl = new Label(b.getStatus());
                statusLbl.setTextFill(b.getStatus().equals("BOOKED") ? Color.GREEN : Color.RED);
                statusLbl.setStyle("-fx-font-weight: bold;");

                Button cancelBtn = new Button("Cancel Ticket");
                cancelBtn.setStyle("-fx-background-color: #E53935; -fx-text-fill: white;");
                cancelBtn.setDisable(!b.getStatus().equals("BOOKED"));

                cancelBtn.setOnAction(e -> {
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to cancel?");
                    if (confirm.showAndWait().get() == ButtonType.OK) {
                        dataStore.cancelBooking(b.getBookingId());
                        System.out.println("SMS sent: Ticket " + b.getBookingId() + " Cancelled.");
                        new Alert(Alert.AlertType.INFORMATION, "Ticket Cancelled. Refund Initiated.").show();
                        showMyBookings();
                    }
                });

                statusBox.getChildren().addAll(statusLbl, cancelBtn);

                card.getChildren().addAll(info, details, new Region(), statusBox);
                HBox.setHgrow(details, Priority.ALWAYS);

                list.getChildren().add(card);
            }
            scroll.setContent(list);
            scroll.setFitToWidth(true);
            content.getChildren().add(scroll);
        }

        mainLayout.setCenter(content);
        setScene(new Scene(mainLayout, 1200, 800));
    }

    // ==========================================
    // HELPERS
    // ==========================================
    private HBox createNavbar() {
        HBox navbar = new HBox(20);
        navbar.getStyleClass().add("navbar");
        navbar.setAlignment(Pos.CENTER_LEFT);

        Text logo = new Text("SRM BusConnect");
        logo.setFill(Color.WHITE);
        logo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        logo.setOnMouseClicked(e -> showDashboard());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label home = new Label("Home");
        home.getStyleClass().add("nav-link");
        home.setOnMouseClicked(e -> showDashboard());

        Label bookings = new Label("My Bookings");
        bookings.getStyleClass().add("nav-link");
        bookings.setOnMouseClicked(e -> showMyBookings());

        Label support = new Label("Support");
        support.getStyleClass().add("nav-link");

        Label logout = new Label("Logout");
        logout.getStyleClass().add("nav-link");
        logout.setOnMouseClicked(e -> {
            dataStore.logout();
            showLoginScreen();
        });

        navbar.getChildren().addAll(logo, spacer, home, bookings, support, logout);
        return navbar;
    }

    private void setScene(Scene scene) {
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

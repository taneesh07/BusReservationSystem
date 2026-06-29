package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.service.AuthService;
import javafx.fxml.FXML;

public class NavbarController {

    private AuthService authService = new AuthService();

    @FXML
    public void handleHome() {
        Main.setRoot("DashboardView");
    }

    @FXML
    public void handleMyBookings() {
        Main.setRoot("MyBookingsView");
    }

    @FXML
    public void handleCancelTicket() {
        Main.setRoot("MyBookingsView"); // Or a specific cancel view
    }

    @FXML
    public void handleSupport() {
        // Show support dialog
    }

    @FXML
    public void handleLogout() {
        authService.logout();
        Main.setRoot("LoginView");
    }
}

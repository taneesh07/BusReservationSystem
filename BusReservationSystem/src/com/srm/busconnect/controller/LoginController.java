package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.model.User;
import com.srm.busconnect.service.AuthService;
import com.srm.busconnect.util.AlertHelper;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Window;

public class LoginController {

    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;

    private AuthService authService = new AuthService();

    @FXML
    public void handleLogin() {
        Window owner = emailField.getScene().getWindow();

        if (emailField.getText().isEmpty()) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please enter your email/mobile.");
            return;
        }
        if (passwordField.getText().isEmpty()) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please enter your password.");
            return;
        }

        User user = authService.login(emailField.getText(), passwordField.getText());
        if (user != null) {
            // AlertHelper.showAlert(Alert.AlertType.INFORMATION, owner, "Success", "Login
            // Successful! Welcome " + user.getFullName());
            // Navigate to Dashboard
            Main.setRoot("DashboardView");
        } else {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Login Failed", "Invalid credentials.");
        }
    }

    @FXML
    public void handleSignUpLink() {
        Main.setRoot("SignupView");
    }

    @FXML
    public void handleGoogleLogin() {
        AlertHelper.showAlert(Alert.AlertType.INFORMATION, emailField.getScene().getWindow(), "Info",
                "Google Login simulation...");
    }

    @FXML
    public void handleForgotPassword() {
        AlertHelper.showAlert(Alert.AlertType.INFORMATION, emailField.getScene().getWindow(), "Info",
                "Forgot Password simulation...");
    }
}

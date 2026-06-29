package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.service.AuthService;
import com.srm.busconnect.util.AlertHelper;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Window;

public class SignupController {

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField mobileField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;

    private AuthService authService = new AuthService();

    @FXML
    public void handleSignUp() {
        Window owner = fullNameField.getScene().getWindow();

        if (fullNameField.getText().isEmpty() || mobileField.getText().isEmpty() ||
                emailField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please fill all fields.");
            return;
        }

        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Passwords do not match.");
            return;
        }

        boolean success = authService.signUp(fullNameField.getText(), mobileField.getText(),
                emailField.getText(), passwordField.getText());

        if (success) {
            AlertHelper.showAlert(Alert.AlertType.INFORMATION, owner, "Success",
                    "Account created successfully! Please Login.");
            Main.setRoot("LoginView");
        } else {
            AlertHelper.showAlert(Alert.AlertType.ERROR, owner, "Registration Failed",
                    "Mobile or Email already exists.");
        }
    }

    @FXML
    public void handleLoginLink() {
        Main.setRoot("LoginView");
    }
}

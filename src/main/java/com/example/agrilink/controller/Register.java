package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.utils.ConnectionSingleton;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Register {

    @FXML
    private TextField emailField;
    @FXML
    private TextField nameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPassword;
    @FXML
    private TextField locationField;
    @FXML
    private ToggleGroup user1;




    // ================= REGISTER BUTTON =================
    @FXML
    void onRegisterClick() {

        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String confirm = confirmPassword.getText();
        String location = locationField.getText();


        Toggle selectedToggle = user1.getSelectedToggle();
        if (selectedToggle == null) {
            showError("Please select user type");
            return;
        }

        String userAccess = ((RadioButton) selectedToggle).getText();

        // Basic validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || location.isEmpty()) {
            showError("All fields are required");
            return;
        }

        if (!password.equals(confirm)) {
            showError("Passwords do not match");
            return;
        }

        boolean success = insertIntoDatabase(name, email, password, location, userAccess);

        if (success)
        {
            alert();
            HelloApplication.sceneChanger("login.fxml");
        }
    }




    @FXML
    void onSigninClick() {
        HelloApplication.sceneChanger("login.fxml");}






    // ================= DATABASE INSERT =================
    boolean insertIntoDatabase(String name, String email, String password, String location, String userAccess) {

        String sql;

        if (userAccess.equalsIgnoreCase("farmers")) {
            sql = "INSERT INTO farmers (name, email, password, location) VALUES (?, ?, ?, ?)";
        } else {
            sql = "INSERT INTO buyers (name, email, password, location) VALUES (?, ?, ?, ?)";
        }


        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, location);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            showError("Email already exists or database error");
            return false;
        }
    }






    // ================= SUCCESS ALERT =================
    void alert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Your registration is completed successfully!");
        alert.showAndWait();
    }



    // ================= ERROR ALERT =================
    void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.utils.ConnectionSingleton;
import com.example.agrilink.utils.UserSession;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;

public class Login {
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ToggleGroup user;

    // ================= LOGIN BUTTON =================
    @FXML
    void onLoginClick() {

        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showError("Email and password required");
            return;
        }

        Toggle toggle = user.getSelectedToggle();
        if (toggle == null) {
            showError("Select Farmer or Buyer");
            return;
        }

        String role = ((RadioButton) toggle).getText();

        if (checkLogin(email, password, role))
        {
            alert();
            if (role.equalsIgnoreCase("farmers"))
            {
                insertLoggeddetails("farmers");
                HelloApplication.sceneChanger("farmer_dashboard.fxml");

            } else if (role.equalsIgnoreCase("buyers")) {
                insertLoggeddetails("buyers");
                HelloApplication.sceneChanger("buyer_dashboard.fxml");

            } else if (role.equalsIgnoreCase("admins")) {
                insertLoggeddetails("admins");
                HelloApplication.sceneChanger("admin_dashboard.fxml");
            }
        }
    }




    // ================= DATABASE LOGIN CHECK =================
    private boolean checkLogin(String email, String password, String role)
    {
        String sql;

        if (role.equalsIgnoreCase("farmers")) {
            sql = "SELECT farmer_id FROM farmers WHERE email=? AND password=?";
        } else if (role.equalsIgnoreCase("buyers")) {
            sql = "SELECT buyer_id FROM buyers WHERE email=? AND password=?";
        } else {
            sql = "SELECT admin_id FROM admins WHERE email=? AND password=?";
        }

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // ✅ STORE USER ID IN SESSION (YOUR APPROACH)
                if (role.equalsIgnoreCase("farmers")) {
                    UserSession.userId = rs.getInt("farmer_id");

                } else if (role.equalsIgnoreCase("buyers")) {
                    UserSession.userId = rs.getInt("buyer_id");

                } else {
                    UserSession.userId = rs.getInt("admin_id");
                }

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showError("Database error");
        }

        return false;
    }






    // ============= INSERT LOGGED IN INFORMATION ==========
    // ============= INSERT LOGGED IN INFORMATION ==========
    private void insertLoggeddetails(String userRole) {

        String sql = "INSERT INTO logs (user, id) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userRole);          // farmers / buyers / admins
            ps.setInt(2, UserSession.userId);   // logged-in user ID
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }












    // ================= REGISTER =================
    @FXML
    void registerClick() {
        HelloApplication.sceneChanger("register.fxml");
    }

    // ================= ALERTS =================
    private void alert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("You have successfully logged in!");
        alert.showAndWait();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Failed");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

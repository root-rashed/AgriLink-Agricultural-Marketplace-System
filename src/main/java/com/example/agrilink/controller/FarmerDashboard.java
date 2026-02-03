package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Product;
import com.example.agrilink.utils.UserSession;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class FarmerDashboard implements Initializable {

    public Button dashboardButton;

    @FXML
    public Label income;

    @FXML
    public Label pendingoder;

    @FXML
    public Label totalorder;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dashboardButton.setDisable(false);
        dashboardButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );

        // ------------------ LAMBDA DASHBOARD CALCULATION ------------------
        int farmerId = UserSession.userId; // get logged-in farmer ID

        // Fetch products from DB
        List<Product> allProducts = fetchProductsFromDB();

        // Filter products for this farmer
        List<Product> farmerProducts = allProducts.stream()
                .filter(p -> p.getFarmerId() == farmerId)
                .toList(); // Java 16+ (.collect(Collectors.toList()) for Java 8)

        // Total orders
        long totalOrders = farmerProducts.size();

        // Pending orders
        long pendingOrders = farmerProducts.stream()
                .filter(p -> "pending".equalsIgnoreCase(p.getStatus()))
                .count();

        // Total income from COMPLETED orders
        double totalIncome = farmerProducts.stream()
                .filter(p -> "COMPLETED".equalsIgnoreCase(p.getStatus()))
                .mapToDouble(Product::getPrice)
                .sum();

        // Set labels
        totalorder.setText(String.valueOf(totalOrders));
        pendingoder.setText(String.valueOf(pendingOrders));
        income.setText("৳ " + totalIncome);
    }

    // ------------------ DATABASE FETCH ------------------
    private List<Product> fetchProductsFromDB() {
        List<Product> productList = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/final"; // replace with your DB
        String user = "root"; // DB username
        String password = "371946852R"; // DB password

        String sql = "SELECT product_id, farmer_id, product_name, category, quantity, price, status, created_at " +
                "FROM products";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Product p = new Product(
                        rs.getInt("product_id"),
                        rs.getInt("farmer_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("quantity"),
                        rs.getDouble("price"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at"));
                productList.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productList;
    }


    // ================== Scene Changes ==================
    @FXML
    void proButtonClick() { HelloApplication.sceneChanger("farmer_myProducts.fxml"); }

    @FXML
    void anaButtonClick() { HelloApplication.sceneChanger("farmer_analytics.fxml"); }

    @FXML
    void traButtonClick() { HelloApplication.sceneChanger("farmer_transactions.fxml"); }

    @FXML
    void trainingButtonClick() { HelloApplication.sceneChanger("farmer_training.fxml"); }

    @FXML
    void subButtonClick() { HelloApplication.sceneChanger("farmer_subscription.fxml"); }

    @FXML
    void setButtonClick() { HelloApplication.sceneChanger("farmer_settings.fxml"); }





    // ================== Log out ==================
    @FXML
    void logOutClick() { HelloApplication.sceneChanger("landing.fxml"); }

    // ================== Hover In ==================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if (btn != dashboardButton) {
            btn.setStyle(
                    "-fx-background-color: linear-gradient(to right, #34d058, #28a745);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 17px;" +
                            "-fx-font-weight: 600;" +
                            "-fx-background-radius: 14;" +
                            "-fx-padding: 10 20;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 12, 0, 0, 4);"
            );
        }
    }

    // ================== Hover Out ==================
    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if (btn == dashboardButton) {
            btn.setStyle(
                    "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                            "-fx-text-fill: #ffffff;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-weight: 600;" +
                            "-fx-background-radius: 16;" +
                            "-fx-padding: 12 22;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
            );
        } else {
            btn.setStyle(
                    "-fx-background-color: #ffffff;" +
                            "-fx-text-fill: #2c3e50;" +
                            "-fx-font-size: 15px;" +
                            "-fx-font-weight: 500;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #e5e7eb;" +
                            "-fx-border-radius: 14;" +
                            "-fx-padding: 10 20;" +
                            "-fx-cursor: hand;"
            );
        }
    }
}

package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class Admin_Dashboard implements Initializable {
    public Button dashboardButton;


    @FXML
    public Label revenue;
    @FXML
    public Label pendingoder;
    @FXML
    public Label totalorder;
    @FXML
    public Label totalCompleted;
    @FXML
    public Label profit;
    @FXML
    public Label delivery;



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

        // Fetch ALL products (admin sees everything)
        List<Product> products = fetchProductsFromDB();

        // Total orders
        long totalOrders = products.size();

        // Pending orders
        long pendingOrders = products.stream()
                .filter(p -> "pending".equalsIgnoreCase(p.getStatus()))
                .count();

        // Completed orders
        long completedOrders = products.stream()
                .filter(p -> "COMPLETED".equalsIgnoreCase(p.getStatus()))
                .count();

        // Total income (only COMPLETED)
        double totalAmount = products.stream().filter(p -> "COMPLETED".equalsIgnoreCase(p.getStatus())).mapToDouble(Product::getPrice).sum();
        double totalRevenue = totalAmount*0.05 + totalOrders*200;

        double totalProfit = totalRevenue - completedOrders*100;
        double totalDelivery = totalRevenue -totalProfit;



        // Set UI
        totalorder.setText(String.valueOf(totalOrders));
        pendingoder.setText(String.valueOf(pendingOrders));
        totalCompleted.setText(String.valueOf(completedOrders));

        revenue.setText("৳ " + totalRevenue);
        profit.setText("৳ " + totalProfit);
        delivery.setText("৳  -" + totalDelivery);
    }



    private List<Product> fetchProductsFromDB() {

        List<Product> productList = new ArrayList<>();

        String sql = """
        SELECT product_id, farmer_id, product_name, category,
               quantity, price, status, created_at
        FROM products
    """;

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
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
                        rs.getTimestamp("created_at")
                );
                productList.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productList;
    }


    //==========================Scene Change=====================
    @FXML
    void setClick() {
        HelloApplication.sceneChanger("admin_setDaily.fxml");
    }
    @FXML
    void reportsClick() {HelloApplication.sceneChanger("admin_reports.fxml");}
    @FXML
    void manClick() {HelloApplication.sceneChanger("admin_manage.fxml");}
    @FXML
    void allClick() {HelloApplication.sceneChanger("admin_all.fxml");}
    @FXML
    void logsClick() {HelloApplication.sceneChanger("admin_logs.fxml");}
    @FXML
    void setButtonClick() {HelloApplication.sceneChanger("admin_settings.fxml");}




    //==============Hover In=================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if(btn != dashboardButton) {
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



    //============Hover Out==============
    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if(btn == dashboardButton) {
            // keep green gradient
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
            // reset sidebar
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


    // =============== Log out =============
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }
}

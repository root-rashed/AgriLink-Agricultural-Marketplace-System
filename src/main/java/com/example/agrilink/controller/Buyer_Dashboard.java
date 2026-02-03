package com.example.agrilink.controller;
import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Transaction;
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

public class Buyer_Dashboard implements Initializable {
    public Button dashboardButton;

    @FXML
    public Label totalbought;
    @FXML
    public Label totalspent;



    // ========= INITIALIZE ===============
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



        int buyerId = UserSession.userId; // get logged-in buyer ID
        // Fetch transactions from DB
        List<Transaction> allTransactions = fetchTransactionsFromDB();
        // Filter transactions for this buyer
        List<Transaction> buyerTransactions = allTransactions.stream().filter(t -> t.getBuyerId() == buyerId).toList(); // Java 16+ (.collect(Collectors.toList()) for Java 8)
        // Total products bought
        long totalBought = buyerTransactions.size();
        // Total spent (only COMPLETED transactions)
        double totalSpentValue = buyerTransactions.stream().filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus())).mapToDouble(Transaction::getPrice).sum();





        // Set labels
        totalbought.setText(String.valueOf(totalBought));
        totalspent.setText("৳ " + totalSpentValue);
    }



    // ------------------ DATABASE FETCH ------------------
    private List<Transaction> fetchTransactionsFromDB() {
        List<Transaction> transactionList = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/final"; // replace with your DB
        String user = "root"; // DB username
        String password = "371946852R"; // DB password
        String sql = "SELECT product_id, farmer_id, buyer_id, price, status, created_at FROM transactions";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getInt("product_id"),
                        rs.getInt("farmer_id"),
                        rs.getInt("buyer_id"),
                        rs.getInt("price"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                );
                transactionList.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactionList;
    }









    //==========================Scene Change=====================
    @FXML
    void allClick() {
        HelloApplication.sceneChanger("buyer_availableCrops.fxml");
    }
    @FXML
    void conClick() {HelloApplication.sceneChanger("buyer_confirmPurchase.fxml");}
    @FXML
    void wallClick() {HelloApplication.sceneChanger("buyer_wallet.fxml");}
    @FXML
    void purClick() {HelloApplication.sceneChanger("buyer_viewHistory.fxml");}
    @FXML
    void setButtonClick() {HelloApplication.sceneChanger("buyer_settings.fxml");}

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




    // =============== Log out =============
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }
}

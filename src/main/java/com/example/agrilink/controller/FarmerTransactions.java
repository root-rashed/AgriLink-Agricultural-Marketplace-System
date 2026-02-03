package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Transaction;
import com.example.agrilink.utils.UserSession;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class FarmerTransactions implements Initializable {

    @FXML private Button traButton;

    @FXML private TableView<Transaction> transactionTable;
    @FXML private TableColumn<Transaction, Integer> productidCol;
    @FXML private TableColumn<Transaction, Integer> buyeridcol;
    @FXML private TableColumn<Transaction, Integer> priceCol;
    @FXML private TableColumn<Transaction, String> statusCol;
    @FXML private TableColumn<Transaction, Timestamp> dateCol;



    private final ObservableList<Transaction> transactionList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Highlight the "My Transactions" button
        traButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );

        // Bind table columns to Transaction getters
        productidCol.setCellValueFactory(new PropertyValueFactory<>("productId"));
        buyeridcol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        loadTransactions();
        transactionTable.setItems(transactionList);
    }

    private void loadTransactions() {
        transactionList.clear();

        String sql = """
            SELECT product_id, farmer_id, buyer_id, price, status, created_at
            FROM transactions
            WHERE farmer_id = ?
            ORDER BY created_at DESC
        """;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, UserSession.userId); // logged-in farmer

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Transaction transaction = new Transaction(
                        rs.getInt("product_id"),
                        rs.getInt("farmer_id"),
                        rs.getInt("buyer_id"),
                        rs.getInt("price"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                );
                transactionList.add(transaction);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================== NAVIGATION ==================
    @FXML void dashboardButton() { HelloApplication.sceneChanger("farmer_dashboard.fxml"); }
    @FXML void proButtonClick() { HelloApplication.sceneChanger("farmer_myProducts.fxml"); }
    @FXML void anaButtonClick() { HelloApplication.sceneChanger("farmer_analytics.fxml"); }
    @FXML void trainingButtonClick() { HelloApplication.sceneChanger("farmer_training.fxml"); }
    @FXML void subButtonClick() { HelloApplication.sceneChanger("farmer_subscription.fxml"); }
    @FXML void setButtonClick() { HelloApplication.sceneChanger("farmer_settings.fxml"); }
    @FXML void logOutClick() { HelloApplication.sceneChanger("landing.fxml"); }



    //==============Hover In=================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if(btn != traButton) {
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
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent)
    {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if (btn == traButton) {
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

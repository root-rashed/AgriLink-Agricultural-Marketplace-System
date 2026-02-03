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

public class Admin_all implements Initializable {
    public Button all;

    @FXML
    public TableView<Transaction> transactionTable;
    @FXML
    public TableColumn<Transaction, Integer> productidCol;
    @FXML
    public TableColumn<Transaction, Integer> farmeridcol;
    @FXML
    public TableColumn<Transaction, Integer> buyeridcol;
    @FXML
    public TableColumn<Transaction, Integer> priceCol;
    @FXML
    public TableColumn<Transaction, String> statusCol;
    @FXML
    public TableColumn<Transaction, Timestamp> dateCol;


    private final ObservableList<Transaction> transactionList = FXCollections.observableArrayList();


    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        all.setDisable(false);

        all.setStyle(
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
        farmeridcol.setCellValueFactory(new PropertyValueFactory<>("farmerId"));
        buyeridcol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        loadTransactions();
        transactionTable.setItems(transactionList);
    }



    // =============== LOAD DATABASE =================
    private void loadTransactions() {
        transactionList.clear();

        String sql = """
            SELECT product_id, farmer_id, buyer_id, price, status, created_at
            FROM transactions
            ORDER BY created_at DESC
        """;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {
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



    //==========================Scene Change=====================
    @FXML
    void dashboardButtonClick() {
        HelloApplication.sceneChanger("admin_dashboard.fxml");
    }
    @FXML
    void setClick() {HelloApplication.sceneChanger("admin_setDaily.fxml");}
    @FXML
    void reportsClick() {HelloApplication.sceneChanger("admin_reports.fxml");}
    @FXML
    void manClick() {HelloApplication.sceneChanger("admin_manage.fxml");}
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

        if(btn != all) {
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

        if(btn == all) {
            // keep green gradient
            btn.setStyle(
                    "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                            "-fx-text-fill: #ffffff;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-weight: 600;" +
                            "-fx-background-radius: 16;" +
                            "-fx-padding: 12 22;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);");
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

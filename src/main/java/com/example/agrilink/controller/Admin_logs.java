package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Log;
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

public class Admin_logs implements Initializable {

    // ================= FXML =================
    @FXML
    private Button logs;

    @FXML
    private TableView<Log> tableView;
    @FXML
    private TableColumn<Log, String> userRole;
    @FXML
    private TableColumn<Log, Integer> userId;
    @FXML
    private TableColumn<Log, Timestamp> loggedInTime;



    // ================= DATA =================
    private final ObservableList<Log> logObservableList =
            FXCollections.observableArrayList();



    // ================= INITIALIZE =================
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        logs.setDisable(false);
        logs.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );

        // Table bindings
        userRole.setCellValueFactory(new PropertyValueFactory<>("user"));
        userId.setCellValueFactory(new PropertyValueFactory<>("id"));
        loggedInTime.setCellValueFactory(new PropertyValueFactory<>("time"));

        loadLoggedDetails();
        tableView.setItems(logObservableList);
    }



    // ================= LOAD LOGS =================
    private void loadLoggedDetails() {

        logObservableList.clear();

        String sql = "SELECT user, id, time FROM logs ORDER BY time DESC";

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Log log = new Log(
                        rs.getString("user"),
                        rs.getInt("id"),
                        rs.getTimestamp("time")
                );
                logObservableList.add(log);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    // ================= SCENE CHANGES =================
    @FXML
    void dashboardButtonClick() {
        HelloApplication.sceneChanger("admin_dashboard.fxml");
    }

    @FXML
    void setClick() {
        HelloApplication.sceneChanger("admin_setDaily.fxml");
    }

    @FXML
    void reportsClick() {
        HelloApplication.sceneChanger("admin_reports.fxml");
    }

    @FXML
    void manClick() {
        HelloApplication.sceneChanger("admin_manage.fxml");
    }

    @FXML
    void allClick() {
        HelloApplication.sceneChanger("admin_all.fxml");
    }

    @FXML
    void setButtonClick() {
        HelloApplication.sceneChanger("admin_settings.fxml");
    }

    // ================= HOVER EFFECTS =================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if (btn != logs) {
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

    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if (btn == logs) {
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

    // ================= LOG OUT =================
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }
}

package com.example.agrilink.controller;
import com.example.agrilink.HelloApplication;
import com.example.agrilink.utils.UserSession;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.awt.*;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class Buyer_Settings implements Initializable {

    // Logged-in user ID
    public int id = UserSession.userId;

    public Button setButton;


    public TextField nm;
    public TextField em;
    public TextField loc;
    public  TextField pass;



    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        loadFromDatabase(id);
        setButton.setDisable(false);

        setButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );
    }


    // ================= Load From Database =================
    public void loadFromDatabase(int id) {
        String sql = "SELECT name, email, location,password FROM buyers WHERE buyer_id = ?";

        try (
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                nm.setText(resultSet.getString("name"));
                em.setText(resultSet.getString("email"));
                loc.setText(resultSet.getString("location"));
                pass.setText(resultSet.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    //============== Update insert into database ============
    @FXML
    void onUpdateClick()
    {
        String sql = "UPDATE buyers SET name = ?, email = ?, location = ?, password = ? WHERE buyer_id = ?";

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setString(1, nm.getText());
            preparedStatement.setString(2, em.getText());
            preparedStatement.setString(3,loc.getText());
            preparedStatement.setString(4, pass.getText());
            preparedStatement.setInt(5, UserSession.userId);

            preparedStatement.executeUpdate();
            alert();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    //==========================Scene Change=====================
    @FXML
    void dashboardClick() {HelloApplication.sceneChanger("buyer_dashboard.fxml");}
    @FXML
    void allClick() {HelloApplication.sceneChanger("buyer_availableCrops.fxml");}
    @FXML
    void conClick() {HelloApplication.sceneChanger("buyer_confirmPurchase.fxml");}
    @FXML
    void wallClick() {HelloApplication.sceneChanger("buyer_wallet.fxml");}
    @FXML
    void purClick() {HelloApplication.sceneChanger("buyer_viewHistory.fxml");}


    void alert()
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText("Successfully updated");
        alert.showAndWait();
    }


    //==============Hover In=================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if(btn != setButton) {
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

        if(btn == setButton) {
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
        UserSession.userId = 0;
        HelloApplication.sceneChanger("landing.fxml");
    }
}

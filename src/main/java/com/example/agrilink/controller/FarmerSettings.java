package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import com.example.agrilink.utils.UserSession;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class FarmerSettings implements Initializable {

    // Logged-in user ID
    public int id = UserSession.userId;

    @FXML
    public Button setButton;


    @FXML
    public TextField emailSettings;
    @FXML
    public TextField locationSettings;
    @FXML
    public TextField nameSettings;
    @FXML
    public TextField passwordSettings;




    // ================= Initialization =================
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadFromDatabase(id);

        if (setButton != null) {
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
    }




    // ================= Load From Database =================
    public void loadFromDatabase(int id)
    {

        String sql = "SELECT name, email, location, password FROM farmers WHERE farmer_id = ?";

        try (
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next())
            {
                nameSettings.setText(resultSet.getString("name"));
                emailSettings.setText(resultSet.getString("email"));
                locationSettings.setText(resultSet.getString("location"));
                passwordSettings.setText(resultSet.getString("password"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    //============== Update insert into database ============
    @FXML
    void onUpdateClick() {
        String sql = "UPDATE farmers SET name = ?, email = ?, location = ?, password = ? WHERE farmer_id = ?";

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setString(1, nameSettings.getText());
            preparedStatement.setString(2, emailSettings.getText());
            preparedStatement.setString(3, locationSettings.getText());
            preparedStatement.setString(4, passwordSettings.getText());
            preparedStatement.setInt(5, UserSession.userId);

            preparedStatement.executeUpdate();
            alert();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    void alert()
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText("Successfully updated");
        alert.showAndWait();
    }





    // ================= Logout =================
    @FXML
    void logOutClick() {
        UserSession.userId = 0;
        HelloApplication.sceneChanger("landing.fxml");
    }


    // ================= Scene Navigation =================
    @FXML
    void dashboardButton() {HelloApplication.sceneChanger("farmer_dashboard.fxml");}
    @FXML
    void proButtonClick() {HelloApplication.sceneChanger("farmer_myProducts.fxml");}
    @FXML
    void anaButtonClick() {HelloApplication.sceneChanger("farmer_analytics.fxml");}
    @FXML
    void traButtonClick() {HelloApplication.sceneChanger("farmer_transactions.fxml");}
    @FXML
    void trainingButtonClick() {HelloApplication.sceneChanger("farmer_training.fxml");}
    @FXML
    void onsubButtonClick() {HelloApplication.sceneChanger("farmer_subscription.fxml");}



    // ================= Hover In =================
    @FXML
    public void hoverIn(MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if (btn != setButton) {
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


    // ================= Hover Out =================
    @FXML
    public void hoverOut(MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if (btn == setButton) {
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

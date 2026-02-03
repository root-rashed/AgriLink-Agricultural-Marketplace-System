package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class Buyer_wallet implements Initializable {
    public Button wallClick;


    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        wallClick.setDisable(false);

        wallClick.setStyle(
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


    //==========================Scene Change=====================
    @FXML
    void dashboardClick() {HelloApplication.sceneChanger("buyer_dashboard.fxml");}
    @FXML
    void allClick() {HelloApplication.sceneChanger("buyer_availableCrops.fxml");}
    @FXML
    void conClick() {HelloApplication.sceneChanger("buyer_confirmPurchase.fxml");}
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

        if(btn != wallClick) {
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

        if(btn == wallClick) {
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

package com.example.agrilink.controller;
import com.example.agrilink.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class FarmerSubscription implements Initializable
{
    public Button subButton;

    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        subButton.setDisable(false);

        subButton.setStyle(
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
    void dashboardButton(){HelloApplication.sceneChanger("farmer_dashboard.fxml");}
    @FXML
    void proButtonClick() {
        HelloApplication.sceneChanger("farmer_myProducts.fxml");
    }
    @FXML
    void anaButtonClick() {HelloApplication.sceneChanger("farmer_analytics.fxml");}
    @FXML
    void traButtonClick(){HelloApplication.sceneChanger("farmer_transactions.fxml");}
   @FXML
   void trainingButtonClick(){HelloApplication.sceneChanger("farmer_training.fxml");}
    @FXML
    void setButtonClick() {HelloApplication.sceneChanger("farmer_settings.fxml");}




    //==============Hover In=================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();

        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if(btn != subButton) {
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

        if(btn == subButton) {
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

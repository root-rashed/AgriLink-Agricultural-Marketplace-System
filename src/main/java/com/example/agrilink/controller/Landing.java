package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

import java.awt.*;
import java.net.URI;

public class Landing {



    @FXML
    void onContactClick(ActionEvent event)
    {

    }



    // For Login
    @FXML
    void logInClick() {HelloApplication.sceneChanger("login.fxml");}



    @FXML
    public void onFacebookClick(MouseEvent mouseEvent) {
        try {
            Desktop.getDesktop().browse(new URI("https://www.facebook.com/"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    public void onTwitterClick(MouseEvent mouseEvent) {
        try {
            Desktop.getDesktop().browse(new URI("https://x.com/"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    public void onLinkdeinClick(MouseEvent mouseEvent) {
        try {
            Desktop.getDesktop().browse(new URI("https://www.linkedin.com/"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

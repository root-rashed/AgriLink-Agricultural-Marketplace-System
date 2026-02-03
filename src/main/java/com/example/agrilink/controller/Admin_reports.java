package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class Admin_reports implements Initializable {
    public Button reports;

    // Charts
    @FXML public AreaChart<String, Number> areaChart;
    @FXML public PieChart pi;


    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        reports.setDisable(false);

        reports.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );


        // ================= AreaChart (Daily Revenues) =================
        XYChart.Series<String, Number> revenueSeries = new XYChart.Series<>();
        revenueSeries.setName("Daily Revenue");

        revenueSeries.getData().add(new XYChart.Data<>("1", 120));
        revenueSeries.getData().add(new XYChart.Data<>("2", 150));
        revenueSeries.getData().add(new XYChart.Data<>("3", 180));
        revenueSeries.getData().add(new XYChart.Data<>("4", 210));
        revenueSeries.getData().add(new XYChart.Data<>("5", 190));
        revenueSeries.getData().add(new XYChart.Data<>("6", 230));
        revenueSeries.getData().add(new XYChart.Data<>("7", 170));

        areaChart.getData().add(revenueSeries);
        areaChart.setCreateSymbols(false);
        areaChart.setAnimated(true);




        // ================= PieChart (Users by District) =================
        pi.setData(FXCollections.observableArrayList(
                new PieChart.Data("Dhaka", 45),
                new PieChart.Data("Chittagong", 25),
                new PieChart.Data("Rajshahi", 15),
                new PieChart.Data("Khulna", 15)
        ));
        pi.setLegendVisible(true);
        pi.setAnimated(true);
        pi.setTitle("Users by district");
    }




    //==========================Scene Change=====================
    @FXML
    void dashboardButtonClick() {
        HelloApplication.sceneChanger("admin_dashboard.fxml");
    }
    @FXML
    void setClick() {HelloApplication.sceneChanger("admin_setDaily.fxml");}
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

        if(btn != reports) {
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

        if(btn == reports) {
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

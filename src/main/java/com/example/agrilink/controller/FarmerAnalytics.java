package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class FarmerAnalytics implements Initializable {

    // ================= UI Buttons =================
    @FXML
    private Button anaButton;


    // ================= Charts =====================
    @FXML
    public BarChart<String, Number> barChart;
    @FXML
    public LineChart<String, Number> lineChart;



    // ================= Initialize =================
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Active Analytics Button Style
        anaButton.setDisable(false);
        anaButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );

        loadBarChart();
        loadLineChart();
    }




    // ================= Bar Chart ==================
    private void loadBarChart()
    {
        barChart.getData().clear();

        XYChart.Series<String, Number> sales = new XYChart.Series<>();
        sales.setName("Profit (৳)");

        sales.getData().add(new XYChart.Data<>("Jan", 120));
        sales.getData().add(new XYChart.Data<>("Feb", 150));
        sales.getData().add(new XYChart.Data<>("Mar", 180));
        sales.getData().add(new XYChart.Data<>("Apr", 220));
        sales.getData().add(new XYChart.Data<>("May", 260));
        sales.getData().add(new XYChart.Data<>("Jun", 300));
        barChart.getData().add(sales);
    }



    // ================= Line Chart =================
    private void loadLineChart()
    {
        lineChart.getData().clear();

        XYChart.Series<String, Number> productlisted = new XYChart.Series<>();
        productlisted.setName("Product listed");


        productlisted.getData().add(new XYChart.Data<>("Jan", 8000));
        productlisted.getData().add(new XYChart.Data<>("Feb", 10000));
        productlisted.getData().add(new XYChart.Data<>("Mar", 12000));
        productlisted.getData().add(new XYChart.Data<>("Apr", 15000));
        productlisted.getData().add(new XYChart.Data<>("May", 18000));
        productlisted.getData().add(new XYChart.Data<>("Jun", 22000));

        lineChart.getData().add(productlisted);
    }




















    // ================= Scene Change =================
    @FXML
    void dashboardButtonClick() {
        HelloApplication.sceneChanger("farmer_dashboard.fxml");
    }
    @FXML
    void proButtonClick() {
        HelloApplication.sceneChanger("farmer_myProducts.fxml");
    }
    @FXML
    void traButtonClick() {
        HelloApplication.sceneChanger("farmer_transactions.fxml");
    }
    @FXML
    void trainingButtonClick() {
        HelloApplication.sceneChanger("farmer_training.fxml");
    }
    @FXML
    void subButtonClick() {
        HelloApplication.sceneChanger("farmer_subscription.fxml");
    }
    @FXML
    void setButtonClick() {
        HelloApplication.sceneChanger("farmer_settings.fxml");
    }
    // ================= Log Out =====================
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }

    // ================= Hover In ====================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.03);
        btn.setScaleY(1.03);

        if (btn != anaButton) {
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

    // ================= Hover Out ===================
    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent)
    {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if (btn == anaButton)
        {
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
        } else
        {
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

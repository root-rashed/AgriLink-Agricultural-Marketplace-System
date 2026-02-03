package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Buyer;
import com.example.agrilink.models.Farmer;
import com.example.agrilink.models.Product;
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

public class Admin_manage implements Initializable {

    @FXML
    private Button man;
    @FXML
    private TableView<Farmer> farmertableview;
    @FXML
    private TableColumn<Farmer, Integer> farmeridcolumn;
    @FXML
    private TableColumn<Farmer, String> fnamecolumn;
    @FXML
    private TableColumn<Farmer, String> femailcolumn;
    @FXML
    private TableColumn<Farmer, String> flocationcolumn;

    @FXML
    private TableView<Buyer> buyertableview;
    @FXML
    private TableColumn<Buyer, String> bemailcol;
    @FXML
    private TableColumn<Buyer, Integer> bidcolumn;
    @FXML
    private TableColumn<Buyer, String> blocationcol;
    @FXML
    private TableColumn<Buyer, String> bnamecolumn;



    private final ObservableList<Farmer> farmerList = FXCollections.observableArrayList();
    private final ObservableList<Buyer> buyerList = FXCollections.observableArrayList();



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // ===== Column Mapping =====
        farmeridcolumn.setCellValueFactory(new PropertyValueFactory<>("farmerID"));
        fnamecolumn.setCellValueFactory(new PropertyValueFactory<>("farmerName"));
        femailcolumn.setCellValueFactory(new PropertyValueFactory<>("farmerEmail"));
        flocationcolumn.setCellValueFactory(new PropertyValueFactory<>("farmerAddress"));


        bidcolumn.setCellValueFactory(new PropertyValueFactory<>("buyerID"));
        blocationcol.setCellValueFactory(new PropertyValueFactory<>("buyerAddress"));
        bnamecolumn.setCellValueFactory(new PropertyValueFactory<>("buyerName"));
        bemailcol.setCellValueFactory(new PropertyValueFactory<>("buyerEmail"));


        loadFarmerData();
        loadBuyerData();

    }






    private void loadFarmerData() {

        farmerList.clear();

        String sql = "SELECT farmer_id, name, email, location FROM farmers";

        try (
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/final",
                        "root",
                        "371946852R"
                );
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {
                Farmer farmer = new Farmer(
                        rs.getInt("farmer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("location")
                );
                farmerList.add(farmer);
            }

            farmertableview.setItems(farmerList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    private void loadBuyerData() {

        buyerList.clear();
        String sql = "SELECT buyer_id, name, email, location FROM buyers";
        try (
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/final",
                        "root",
                        "371946852R"
                );
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {
                Buyer buyer = new Buyer(
                        rs.getInt("buyer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("location")
                );
                buyerList.add(buyer);
            }

            buyertableview.setItems(buyerList);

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

        if(btn != man) {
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

        if(btn == man) {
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

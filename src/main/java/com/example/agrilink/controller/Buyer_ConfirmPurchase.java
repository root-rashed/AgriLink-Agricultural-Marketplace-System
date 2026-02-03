package com.example.agrilink.controller;
import com.example.agrilink.HelloApplication;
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

public class Buyer_ConfirmPurchase implements Initializable {

    public Button conClick;

    // ================= TABLE =================
    @FXML
    public TableView<Product> productTableview;
    @FXML
    public TableColumn<Product, Integer> pidColumn;
    @FXML
    public TableColumn<Product, Integer> fidColumn;
    @FXML
    public TableColumn<Product, String> pnameColumn;
    @FXML
    public TableColumn<Product, String> pCateColumn;
    @FXML
    public TableColumn<Product, Double> pQuanColumn;
    @FXML
    public TableColumn<Product, Double> pPriceColumn;
    @FXML
    public TableColumn<Product, Timestamp> pTimeColumn;

    private final ObservableList<Product> productList = FXCollections.observableArrayList();


    // Initializable
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        conClick.setDisable(false);
        conClick.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;" +
                        "-fx-padding: 12 22;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 10, 0, 0, 3);"
        );

        pidColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
        fidColumn.setCellValueFactory(new PropertyValueFactory<>("farmerId"));
        pnameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        pCateColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        pQuanColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        pPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        pTimeColumn.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        loadProducts();
        productTableview.setItems(productList);
    }




    // ================= LOAD sPRODUCTS =================
    private void loadProducts() {
        productList.clear();
        String sql = "SELECT * FROM products WHERE status = ? AND product_id = ?";

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "pending");
            ps.setInt(2, 9);

            // or "pending" depending on DB
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                productList.add(new Product(
                        rs.getInt("product_id"),
                        rs.getInt("farmer_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("quantity"),
                        rs.getDouble("price"),
                        rs.getTimestamp("created_at")
                ));
            }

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
    void wallClick() {HelloApplication.sceneChanger("buyer_wallet.fxml");}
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

        if(btn != conClick) {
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

        if(btn == conClick) {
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

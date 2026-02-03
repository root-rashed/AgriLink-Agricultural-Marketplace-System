package com.example.agrilink.controller;
import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Product;
import com.example.agrilink.utils.UserSession;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;



public class FarmerMyProducts implements Initializable {

    @FXML public Button proButton;

    @FXML public TableView<Product> productTableview;
    @FXML public TableColumn<Product, Integer> pidColumn;
    @FXML public TableColumn<Product, String> pnameColumn;
    @FXML public TableColumn<Product, String> pCateColumn;
    @FXML public TableColumn<Product, Double> pQuanColumn;
    @FXML public TableColumn<Product, Double> pPriceColumn;
    @FXML public TableColumn<Product, String> pStatusColumn;
    @FXML public TableColumn<Product, Timestamp> pTimeColumn;


    private final ObservableList<Product> productList = FXCollections.observableArrayList();



    // ================= INITIALIZE =================
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {

        proButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: 600;" +
                        "-fx-background-radius: 16;"
        );


        // Product ID
        pidColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
        pidColumn.setStyle(
                "-fx-alignment: CENTER;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #424242;"
        );

// Product Name
        pnameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        pnameColumn.setStyle(
                "-fx-alignment: CENTER-LEFT;" +
                        "-fx-padding: 0 0 0 10px;" +
                        "-fx-font-size: 13px;"
        );

// Category
        pCateColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        pCateColumn.setStyle(
                "-fx-alignment: CENTER-LEFT;" +
                        "-fx-padding: 0 0 0 10px;"
        );

// Quantity
        pQuanColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        pQuanColumn.setStyle(
                "-fx-alignment: CENTER;" +
                        "-fx-font-weight: bold;"
        );

// Price
        pPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        pPriceColumn.setStyle(
                "-fx-alignment: CENTER-RIGHT;" +
                        "-fx-padding: 0 10px 0 0;" +
                        "-fx-font-weight: bold;"
        );

        //Status
        pStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        pStatusColumn.setStyle(
                "-fx-alignment: CENTER-RIGHT;" +
                        "-fx-padding: 0 10px 0 0;" +
                        "-fx-font-weight: bold;"
        );

// Created Time
        pTimeColumn.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        pTimeColumn.setStyle(
                "-fx-alignment: CENTER;" +
                        "-fx-font-size: 12px;" +
                        "-fx-text-fill: #616161;"
        );



        loadProducts();
        productTableview.setItems(productList);
    }



// =============== LOAD FROM DATABASE =================
    private void loadProducts()
    {
        productList.clear();

        String sql = "SELECT * FROM products WHERE farmer_id = ?";

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, UserSession.userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                productList.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("quantity"),
                        rs.getDouble("price"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    // ================= ADD PRODUCT POPUP =================
    @FXML
    public void addProductClick(javafx.scene.input.MouseEvent e)
    {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Add Product");

        Label title = new Label("Add New Product");
        title.setStyle("""
        -fx-font-size: 18px;
        -fx-font-weight: bold;
        -fx-text-fill: #2c3e50;
    """);

        TextField name = new TextField();
        name.setPromptText("Product Name");

        TextField category = new TextField();
        category.setPromptText("Product Category");

        TextField quantity = new TextField();
        quantity.setPromptText("Quantity (kg)");

        TextField price = new TextField();
        price.setPromptText("Price (৳)");

        // Common textfield style
        String fieldStyle = """
        -fx-background-radius: 6;
        -fx-border-radius: 6;
        -fx-border-color: #bdc3c7;
        -fx-padding: 8;
    """;

        name.setStyle(fieldStyle);
        category.setStyle(fieldStyle);
        quantity.setStyle(fieldStyle);
        price.setStyle(fieldStyle);

        Button save = new Button("Save");
        Button cancel = new Button("Cancel");

        save.setStyle("""
        -fx-background-color: #27ae60;
        -fx-text-fill: white;
        -fx-font-weight: bold;
        -fx-background-radius: 6;
        -fx-padding: 8 20;
    """);

        cancel.setStyle("""
        -fx-background-color: #e74c3c;
        -fx-text-fill: white;
        -fx-font-weight: bold;
        -fx-background-radius: 6;
        -fx-padding: 8 20;
    """);

        save.setOnAction(ev -> {
            insertProduct(
                    name.getText(),
                    category.getText(),
                    quantity.getText(),
                    price.getText()
            );
            popupStage.close();
        });

        cancel.setOnAction(ev -> popupStage.close());

        HBox buttonBox = new HBox(15, save, cancel);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        VBox layout = new VBox(15,
                title,
                name,
                category,
                quantity,
                price,
                buttonBox
        );

        layout.setPadding(new Insets(25));
        layout.setStyle("""
        -fx-background-color: #ecf0f1;
        -fx-background-radius: 10;
    """);

        Scene scene = new Scene(layout, 360, 380);
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }



    // ================= INSERT PRODUCT =================
    private void insertProduct(String name, String category,
                               String quantity, String price) {

        String sql = """
            INSERT INTO products
            (farmer_id, product_name, category, quantity, price,status)
            VALUES (?, ?, ?, ?, ?,?)
        """;

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, UserSession.userId);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, Double.parseDouble(quantity));
            ps.setDouble(5, Double.parseDouble(price));
            ps.setString(6, "pending");

            ps.executeUpdate();
            loadProducts();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // =============  NAVIGATION ==================
    @FXML
    void dashboardButtonClick() {HelloApplication.sceneChanger("farmer_dashboard.fxml");}
    @FXML void anaButtonClick() {HelloApplication.sceneChanger("farmer_analytics.fxml");}
    @FXML void traButtonClick() {HelloApplication.sceneChanger("farmer_transactions.fxml");}
    @FXML void trainingButtonClick() {HelloApplication.sceneChanger("farmer_training.fxml");}
    @FXML void subButtonClick() {HelloApplication.sceneChanger("farmer_subscription.fxml");}
    @FXML void setButtonClick() {HelloApplication.sceneChanger("farmer_settings.fxml");}



    // ================= LOGOUT =================
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }




    //============================  CSS ======================================

    // ================= HOVER IN =================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent mouseEvent) { Button btn = (Button) mouseEvent.getSource(); btn.setScaleX(1.03); btn.setScaleY(1.03); if(btn != proButton) { btn.setStyle( "-fx-background-color: linear-gradient(to right, #34d058, #28a745);" + "-fx-text-fill: white;" + "-fx-font-size: 17px;" + "-fx-font-weight: 600;" + "-fx-background-radius: 14;" + "-fx-padding: 10 20;" + "-fx-cursor: hand;" + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 12, 0, 0, 4);" ); } }



    // ================= HOVER OUT =================
    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent mouseEvent)
    {
        Button btn = (Button) mouseEvent.getSource();
        btn.setScaleX(1.0);
        btn.setScaleY(1.0);

        if(btn == proButton) {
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

}

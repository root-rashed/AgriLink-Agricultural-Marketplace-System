package com.example.agrilink.controller;

import com.example.agrilink.HelloApplication;
import com.example.agrilink.models.Product;
import com.example.agrilink.utils.UserSession;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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

public class Buyer_AvailableCrops implements Initializable {

    @FXML
    public Button allClick;

    int buyerId = UserSession.userId;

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

    // ================= INITIALIZE =================
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        styleMainButton();

        pidColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
        fidColumn.setCellValueFactory(new PropertyValueFactory<>("farmerId"));
        pnameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        pCateColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        pQuanColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        pPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        pTimeColumn.setCellValueFactory(new PropertyValueFactory<>("createdAt"));


        loadProducts();
        productTableview.setItems(productList);



        productTableview.setRowFactory(tv ->
        {
            TableRow<Product> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 1) {
                    showProductDetails(row.getItem());
                }
            });
            return row;
        });
    }






    // ================= PRODUCT DETAILS POPUP =================
    public void showProductDetails(Product product) {

        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Product Details");


        VBox layout = new VBox(15);
        layout.setStyle("""
            -fx-padding: 20;
            -fx-background-color: white;
            -fx-background-radius: 12;
            -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 4);
        """);

        Label title = new Label("Product Details");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Separator separator = new Separator();

        VBox infoBox = new VBox(8);
        infoBox.getChildren().addAll(
                info("Name", product.getProductName()),
                info("Category", product.getCategory()),
                info("Quantity", product.getQuantity() + " kg"),
                info("Price", "৳" + product.getPrice()),
                info("Farmer ID", String.valueOf(product.getFarmerId())),
                info("Created At", product.getCreatedAt().toString())
        );

        Button buyNowBtn = new Button("Buy Now");
        buyNowBtn.setStyle("""
            -fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-font-weight: bold;
            -fx-background-radius: 8;
            -fx-padding: 8 20;
            -fx-cursor: hand;
        """);

        buyNowBtn.setOnAction(e -> confirmAndBuy(product, popupStage));

        Button closeBtn = new Button("Add to cart");
        closeBtn.setOnAction(e -> insertIntoCart(product.getProductId(),UserSession.userId));


        HBox buttonBox = new HBox(10, buyNowBtn, closeBtn);
        buttonBox.setStyle("-fx-alignment: center;");
        layout.getChildren().addAll(title, separator, infoBox, buttonBox);


        popupStage.setScene(new Scene(layout));
        popupStage.setResizable(false);
        popupStage.showAndWait();
    }


    //=============== INSERT INTO CART ==================
    private void insertIntoCart(int pid, int userid)
    {

    }





    // ========================= BUY FLOW =================
    private void confirmAndBuy(Product product, Stage stage) {

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Purchase");
        confirm.setHeaderText("Buy " + product.getProductName() + "?");
        confirm.setContentText("Price: ৳" + product.getPrice());

        confirm.showAndWait().ifPresent(res -> {
            if (res == ButtonType.OK) {
                insertIntoTransaction(product);
                showAlert(Alert.AlertType.INFORMATION, "Success", "Purchase completed!");
                stage.close();
            }
        });
    }





    private void insertIntoTransaction(Product product) {
        String updateProduct = """
        UPDATE products 
        SET status = ? 
        WHERE product_id = ? AND status = 'PENDING'
    """;

        String insertTransaction = """
        INSERT INTO transactions
        (product_id, farmer_id, buyer_id, price, status, created_at)
        VALUES (?, ?, ?, ?, ?, ?)
    """;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/final", "root", "371946852R")) {

            con.setAutoCommit(false); // 🔐 start transaction


            // 1️⃣ Update product
            try (PreparedStatement psUpdate = con.prepareStatement(updateProduct)) {
                psUpdate.setString(1, "COMPLETED");
                psUpdate.setInt(2, product.getProductId());

                int affected = psUpdate.executeUpdate();
                if (affected == 0) {
                    con.rollback();
                    showAlert(Alert.AlertType.WARNING,
                            "Unavailable",
                            "This product is already sold.");
                    return;
                }
            }

            // 2️⃣ Insert transaction
            try (PreparedStatement psInsert = con.prepareStatement(insertTransaction)) {
                psInsert.setInt(1, product.getProductId());
                psInsert.setInt(2, product.getFarmerId());
                psInsert.setInt(3, buyerId);
                psInsert.setDouble(4, product.getPrice());
                psInsert.setString(5, "COMPLETED");
                psInsert.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
                psInsert.executeUpdate();
            }

            con.commit(); // ✅ success

            // 3️⃣ Refresh UI
            loadProducts();
            productTableview.refresh();

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Purchase failed!");
        }
    }




    // ================= UI HELPERS =================
    private VBox info(String title, String value) {
        Label t = new Label(title + ":");
        t.setStyle("-fx-font-weight: bold;");
        Label v = new Label(value);
        return new VBox(2, t, v);
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }




    // ================= LOAD PRODUCTS =================
    private void loadProducts() {
        productList.clear();

        String sql = "SELECT * FROM products WHERE status = ?";

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/final", "root", "371946852R");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "PENDING");   // or "pending" depending on DB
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




    // ================= BUTTON STYLE =================
    private void styleMainButton() {
        allClick.setStyle("""
            -fx-background-color: linear-gradient(to right, #2ecc71, #27ae60);
            -fx-text-fill: white;
            -fx-font-size: 16px;
            -fx-font-weight: 600;
            -fx-background-radius: 16;
            -fx-padding: 12 22;
            -fx-cursor: hand;
        """);
    }


    // ================= NAVIGATION =================
    @FXML void dashboardClick() { HelloApplication.sceneChanger("buyer_dashboard.fxml"); }
    @FXML void conClick() { HelloApplication.sceneChanger("buyer_confirmPurchase.fxml"); }
    @FXML void wallClick() { HelloApplication.sceneChanger("buyer_wallet.fxml"); }
    @FXML void purClick() { HelloApplication.sceneChanger("buyer_viewHistory.fxml"); }
    @FXML void setButtonClick() { HelloApplication.sceneChanger("buyer_settings.fxml"); }



// ================= HOVER EFFECTS =================
    @FXML
    public void hoverIn(javafx.scene.input.MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setScaleX(1.05);
        btn.setScaleY(1.05);

        if (btn != allClick) {
            btn.setStyle(
                    "-fx-background-color: linear-gradient(to right, #34d058, #28a745);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 17px;" +
                            "-fx-font-weight: 600;" +
                            "-fx-background-radius: 14;" +
                            "-fx-padding: 10 20;" +
                            "-fx-cursor: hand;"
            );
        }
    }



    @FXML
    public void hoverOut(javafx.scene.input.MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setScaleX(1);
        btn.setScaleY(1);

        if (btn == allClick) {
            styleMainButton();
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

    // ================= LOGOUT =================
    @FXML
    void logOutClick() {
        HelloApplication.sceneChanger("landing.fxml");
    }
}

package com.example.agrilink.models;
import java.sql.Timestamp;


public class Product {

    private int productId;
    private int farmerId;
    private String productName;
    private String category;
    private double quantity;
    private double price;
    private String status;
    private Timestamp createdAt;


    public Product(int productId, int farmerId, String productName, String category, double quantity, double price, String status, Timestamp createdAt) {
        this.productId = productId;
        this.farmerId = farmerId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Product(int productId, String productName, String category,
                   double quantity, double price, String status, Timestamp createdAt)
    {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
        this.createdAt = createdAt;
    }



    public Product(int productId, int farmerId, String productName, String category,
                   double quantity, double price, Timestamp createdAt)
    {
        this.productId = productId;
        this.farmerId = farmerId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.createdAt = createdAt;
    }


    public int getFarmerId() {
        return farmerId;
    }

    public String getStatus() {return status;}
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public Timestamp getCreatedAt() { return createdAt; }
}

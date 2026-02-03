package com.example.agrilink.models;

import java.sql.Timestamp;

public class Transaction
{
    private int productId;
    private int farmerId;
    private int buyerId;
    private int price;
    private String status;
    private Timestamp date;


    public Transaction(int productId, int farmerId, int buyerId, int price, String status, Timestamp date) {
        this.productId = productId;
        this.farmerId = farmerId;
        this.buyerId = buyerId;
        this.price = price;
        this.status = status;
        this.date = date;
    }


    public int getProductId() {
        return productId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public int getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public Timestamp getDate() {
        return date;
    }
}

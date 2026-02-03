package com.example.agrilink.models;

public class Buyer {
    private int buyerID;
    private String buyerName;
    private String buyerEmail;
    private String buyerAddress;

    public Buyer(int buyerID, String buyerName, String buyerEmail, String buyerAddress) {
        this.buyerID = buyerID;
        this.buyerName = buyerName;
        this.buyerEmail = buyerEmail;
        this.buyerAddress = buyerAddress;
    }

    public int getBuyerID() {
        return buyerID;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getBuyerEmail() {
        return buyerEmail;
    }

    public String getBuyerAddress() {
        return buyerAddress;
    }
}




package com.example.agrilink.models;

public class Farmer
{
    private int farmerID;
    private String farmerName;
    private String farmerEmail;
    private String farmerAddress;

    public Farmer(int farmerID, String farmerName, String farmerEmail, String farmerAddress)
    {
        this.farmerID = farmerID;
        this.farmerName = farmerName;
        this.farmerEmail = farmerEmail;
        this.farmerAddress = farmerAddress;
    }

    public int getFarmerID()
    {
        return farmerID;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public String getFarmerEmail() {
        return farmerEmail;
    }

    public String getFarmerAddress() {
        return farmerAddress;
    }

}

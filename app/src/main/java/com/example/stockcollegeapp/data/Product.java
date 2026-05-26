package com.example.stockcollegeapp.data;

public class Product {
    private int id;
    private String name;
    private int quantity;
    private int openingQuantity;
    private int soldToday;
    private double sellingPrice;
    private double costPrice;
    private String distributorName;

    public Product(int id, String name, int quantity, double price) {
        this(id, name, quantity, price, price, "Local Distributor", 0);
    }

    public Product(int id, String name, int quantity, double sellingPrice, double costPrice, String distributorName, int soldToday) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.openingQuantity = quantity + soldToday;
        this.soldToday = soldToday;
        this.sellingPrice = sellingPrice;
        this.costPrice = costPrice;
        this.distributorName = distributorName;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getOpeningQuantity() { return openingQuantity; }
    public int getSoldToday() { return soldToday; }
    public double getPrice() { return sellingPrice; }
    public double getSellingPrice() { return sellingPrice; }
    public double getCostPrice() { return costPrice; }
    public String getDistributorName() { return distributorName; }
    public double getGrossAmount() { return soldToday * sellingPrice; }
    public double getInvestmentAmount() { return openingQuantity * costPrice; }
    public double getCurrentStockValue() { return quantity * costPrice; }
    public double getProfitToday() { return soldToday * (sellingPrice - costPrice); }
    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.openingQuantity = quantity + soldToday;
    }
    public void setPrice(double price) { this.sellingPrice = price; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
    public void setCostPrice(double costPrice) { this.costPrice = costPrice; }
    public void setDistributorName(String distributorName) { this.distributorName = distributorName; }
    public void sell(int soldQuantity) {
        quantity -= soldQuantity;
        soldToday += soldQuantity;
        openingQuantity = quantity + soldToday;
    }
}

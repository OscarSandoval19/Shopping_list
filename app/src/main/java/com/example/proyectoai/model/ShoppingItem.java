package com.example.proyectoai.model;

public class ShoppingItem {
    private long id;
    private String productName;
    private String status;
    private String date;

    public ShoppingItem() {}

    public ShoppingItem(String productName, String status, String date) {
        this.productName = productName;
        this.status = status;
        this.date = date;
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

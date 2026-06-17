package com.CellPhoneSalon.model;

import java.util.Date;

public class Transaction {
    private int id;
    private int userId;
    private String type; // "replenishment" или "expense"
    private double amount;
    private String description;
    private String category; // "tariff", "service", "product", "other"
    private Date date;

    public Transaction() {}

    public Transaction(int id, int userId, String type, double amount,
                       String description, String category, Date date) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.date = date;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}

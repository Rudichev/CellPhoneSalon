package com.CellPhoneSalon.model;

public class Service {
    private int id;
    private String name;
    private String category;
    private String type; // "paid" или "free"
    private double price;
    private boolean isActive;

    public Service() {}

    public Service(int id, String name, String category, String type, double price, boolean isActive) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.type = type;
        this.price = price;
        this.isActive = isActive;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}

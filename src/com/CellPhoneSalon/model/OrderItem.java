package com.CellPhoneSalon.model;

import java.util.Map;

public class OrderItem {
    private int id;
    private int orderId;
    private Integer productId; // может быть null для SIM-заказа
    private Map<String, Object> simOrderData; // данные SIM-заказа
    private int quantity;
    private double price;

    public OrderItem() {}

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public Map<String, Object> getSimOrderData() { return simOrderData; }
    public void setSimOrderData(Map<String, Object> simOrderData) { this.simOrderData = simOrderData; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

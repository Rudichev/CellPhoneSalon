package com.CellPhoneSalon.dto;

public class SimOrderRequest {
    private int userId;
    private String passportData;
    private String address;
    private String deliveryTime;
    private Integer tariffId;

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getPassportData() { return passportData; }
    public void setPassportData(String passportData) { this.passportData = passportData; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(String deliveryTime) { this.deliveryTime = deliveryTime; }
    public Integer getTariffId() { return tariffId; }
    public void setTariffId(Integer tariffId) { this.tariffId = tariffId; }
}
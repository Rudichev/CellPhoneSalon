package com.CellPhoneSalon.model;

public class Tariff {
    private int id;
    private String name;
    private double monthlyFee;
    private int internetQuota; // ГБ
    private int minutes;
    private int sms;
    private boolean isActive;

    public Tariff() {}

    public Tariff(int id, String name, double monthlyFee, int internetQuota,
                  int minutes, int sms, boolean isActive) {
        this.id = id;
        this.name = name;
        this.monthlyFee = monthlyFee;
        this.internetQuota = internetQuota;
        this.minutes = minutes;
        this.sms = sms;
        this.isActive = isActive;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getMonthlyFee() { return monthlyFee; }
    public void setMonthlyFee(double monthlyFee) { this.monthlyFee = monthlyFee; }
    public int getInternetQuota() { return internetQuota; }
    public void setInternetQuota(int internetQuota) { this.internetQuota = internetQuota; }
    public int getMinutes() { return minutes; }
    public void setMinutes(int minutes) { this.minutes = minutes; }
    public int getSms() { return sms; }
    public void setSms(int sms) { this.sms = sms; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}

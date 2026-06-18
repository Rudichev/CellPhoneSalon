package com.CellPhoneSalon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tariffs")
public class Tariff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(name = "monthly_fee")
    private double monthlyFee;

    @Column(name = "internet_quota")
    private int internetQuota;

    private int minutes;
    private int sms;

    @Column(name = "is_active")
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


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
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
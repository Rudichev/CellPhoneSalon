package com.CellPhoneSalon.model;

public class User {
    private int id;
    private String fullName;
    private String phone;
    private String email;
    private String password;
    private String passportData;
    private String address;

    public User() {}

    public User(int id, String fullName, String phone, String email, String password) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.password = password;
    }

    public User(int id, String fullName, String phone, String email, String password,
                String passportData, String address) {
        this(id, fullName, phone, email, password);
        this.passportData = passportData;
        this.address = address;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPassportData() { return passportData; }
    public void setPassportData(String passportData) { this.passportData = passportData; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

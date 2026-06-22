package com.fitcart.model;

public class Address {

    private int id;
    private int userId;
    private String fullAddress;
    private String city;
    private String pincode;

    // Default constructor
    public Address() {}

    // Parameterized constructor
    public Address(int id, int userId, String fullAddress, String city, String pincode) {
        this.id = id;
        this.userId = userId;
        this.fullAddress = fullAddress;
        this.city = city;
        this.pincode = pincode;
    }

    // Getters and Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFullAddress() { return fullAddress; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
}
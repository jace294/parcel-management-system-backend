package com.parcel.parcel_management_system.customer.entity;

public class RegisterRequest {

    private Customer customer;

    private String username;

    private String password;

    public RegisterRequest() {
    }

    public RegisterRequest(Customer customer, String username, String password) {
        this.customer = customer;
        this.username = username;
        this.password = password;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
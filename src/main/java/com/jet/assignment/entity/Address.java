package com.jet.assignment.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {


    protected Address() {};

    private String city;
    private String firstLine;
    private String postalCode;

    public String getCity() {
        return this.city;
    }

    public String getFirstLine() {
        return this.firstLine;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public String getFullAddress() {
        return this.firstLine + " " + this.postalCode + " " + this.city;
    }

    public void setCity(String newCity) {
        this.city = newCity;
    }

    public void setFirstLine(String newFirstLine) {
        this.firstLine = newFirstLine;
    }

    public void setPostalCode(String newPostalCode) {
        this.postalCode = newPostalCode;
    }
}
package com.jet.assignment.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Restaurant {

    protected Restaurant() {}

    public Restaurant(Long id, String name, String uniqueName, String logoUrl) {
        this.id = id;
        this.name = name;
        this.uniqueName = uniqueName;
        this.logoUrl = logoUrl;

        this.address = new Address();
        this.rating = new Rating();
        this.cuisines = new ArrayList<>();
    }

    @Id
    private Long id;

    private String name;
    private String uniqueName;

    private Address address;
    private Rating rating;

    private String logoUrl;

    @ManyToMany
    @JoinTable(
        name = "restaurant_cuisine",
        joinColumns = @JoinColumn(name = "restaurant_id"),
        inverseJoinColumns = @JoinColumn(name = "cuisine_id")
    )
    private List<Cuisine> cuisines;

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getUniqueName() {
        return this.uniqueName;
    }

    public Address getAddress() {
        return this.address;
    }

    public Rating getRating() {
        return this.rating;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public List<Cuisine> getCuisines() {
        return this.cuisines;
    }

    public void setAddress(String newCity, String newFirstLine, String newPostalCode) {
        this.address.setCity(newCity);
        this.address.setFirstLine(newFirstLine);
        this.address.setPostalCode(newPostalCode);
    }

    public void setRating(Long newCount, Integer newStar) {
        this.rating.setCount(newCount);
        this.rating.setStar(newStar);
    }

    public void addCuisine(Cuisine newCuisine) {
        this.cuisines.add(newCuisine);
    }
}

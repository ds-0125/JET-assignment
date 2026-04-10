package com.jet.assignment.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Restaurant {

    @Id
    private Long id;

    private String name;
    private String uniqueName;

    private String city;
    private String firstLine;
    private String postalCode;
    private float[] coordinates;

    private int ratingCount;
    private int ratingStar;

    private List<String> cuisines; // TODO: convert this to a custom Cuisine class

    //TODO: create required functions & constructor
}

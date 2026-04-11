package com.jet.assignment.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Cuisine {

    protected Cuisine() {};

    public Cuisine(String name, String uniqueName) {
        this.name = name;
        this.uniqueName = uniqueName;
    }
    
    private String name;
    private String uniqueName;

    public String getName() {
        return this.name;
    }

    public String getUniqueName() {
        return this.uniqueName;
    }
}

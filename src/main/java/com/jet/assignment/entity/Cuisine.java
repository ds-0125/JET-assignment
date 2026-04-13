package com.jet.assignment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cuisine {

    protected Cuisine() {};

    public Cuisine(String name, String uniqueName, Integer count) {
        this.name = name;
        this.uniqueName = uniqueName;
        this.count = count;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;

    @Column(unique = true, nullable = false)
    private String uniqueName;

    private Integer count;

    public String getName() {
        return this.name;
    }

    public String getUniqueName() {
        return this.uniqueName;
    }

    public Integer getCount() {
        return this.count;
    }
}

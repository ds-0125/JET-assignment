package com.jet.assignment.service;

import java.util.List;

import com.jet.assignment.entity.Cuisine;

public interface CuisineService {
    void importCuisines();
    List<Cuisine> getCuisines();
}

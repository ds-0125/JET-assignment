package com.jet.assignment.service;

import java.util.List;

import com.jet.assignment.entity.Restaurant;


public interface RestaurantService {
    void importRestaurants();
    Restaurant getRestaurantById(Long id);
    List<Restaurant> getRestaurantsByCuisine(String uniqueName);
    List<Restaurant> getRestaurants();
}

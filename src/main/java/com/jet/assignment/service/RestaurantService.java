package com.jet.assignment.service;

import java.util.List;

import com.jet.assignment.entity.Restaurant;


public interface RestaurantService {
    Restaurant saveRestaurant();
    Restaurant getRestaurantById(Long id);
    List<Restaurant> fetchRestaurants();
}

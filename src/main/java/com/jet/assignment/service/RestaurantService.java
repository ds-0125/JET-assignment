package com.jet.assignment.service;

import java.util.List;

import com.jet.assignment.entity.Restaurant;


public interface RestaurantService {
    void importRestaurants();
    Restaurant saveRestaurant(Restaurant restaurant);
    Restaurant getRestaurantById(Long id);
    List<Restaurant> getRestaurants();
}

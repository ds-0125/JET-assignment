package com.jet.assignment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jet.assignment.entity.Restaurant;
import com.jet.assignment.service.RestaurantService;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;
    
    @GetMapping
    public List<Restaurant> getRestaurants(@RequestParam(required = false) String cuisine) {
        if (cuisine != null && !cuisine.isBlank()) {
            return restaurantService.getRestaurantsByCuisine(cuisine);
        }
        return restaurantService.getRestaurants();
    }

}

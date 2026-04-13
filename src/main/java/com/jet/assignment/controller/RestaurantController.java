package com.jet.assignment.controller;

import java.util.ArrayList;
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
    public List<Restaurant> getRestaurants(@RequestParam(required = false) String name, @RequestParam(required = false) String cuisine) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCuisine = cuisine != null && !cuisine.isBlank();

        if (hasCuisine && hasName) {
            List<Restaurant> restaurants = restaurantService.getRestaurantsByCuisine(cuisine);
            restaurants.retainAll(restaurantService.getRestaurantsByName(name));
            return restaurants;
        } else if (hasName) {
            return restaurantService.getRestaurantsByName(name);
        } else if (hasCuisine) {
            return restaurantService.getRestaurantsByCuisine(cuisine);
        }
        return restaurantService.getRestaurants();
    }
}

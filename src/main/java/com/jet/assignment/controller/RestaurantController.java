package com.jet.assignment.controller;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jet.assignment.entity.Restaurant;
import com.jet.assignment.service.RestaurantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping
    public List<Restaurant> getRestaurant() {
        return restaurantService.getRestaurants();
    }
    

    @PostMapping
    public ResponseEntity createRestaurant(@RequestBody Restaurant restaurant) throws URISyntaxException {
        Restaurant newRestaurant = restaurantService.saveRestaurant(restaurant);
        return ResponseEntity.created(new URI("/restaurants/" + newRestaurant.getId())).body(newRestaurant);
    }
}

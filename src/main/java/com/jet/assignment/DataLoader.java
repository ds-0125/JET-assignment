package com.jet.assignment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jet.assignment.service.CuisineService;
import com.jet.assignment.service.RestaurantService;

@Component
public class DataLoader implements CommandLineRunner {

    private final RestaurantService restaurantService;
    private final CuisineService cuisineService;

    public DataLoader(RestaurantService restaurantService, CuisineService cuisineService) {
        this.restaurantService = restaurantService;
        this.cuisineService = cuisineService;
    }

    @Override
    public void run(String... args) {

        System.out.println("Cuisine data loading started");
        this.cuisineService.importCuisines();
        System.out.println("Restaurant data started loading");
        this.restaurantService.importRestaurants();
        System.out.println("Data loading finished");
    }
	
}

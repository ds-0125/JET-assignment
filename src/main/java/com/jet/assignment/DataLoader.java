package com.jet.assignment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jet.assignment.service.RestaurantService;

@Component
public class DataLoader implements CommandLineRunner {

    private final RestaurantService service;

    public DataLoader(RestaurantService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        System.out.println("Data loading started");
        service.importRestaurants();
        System.out.println("Data loading finished");
    }
	
}

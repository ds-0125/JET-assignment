package com.jet.assignment.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.jet.assignment.entity.Cuisine;
import com.jet.assignment.entity.Restaurant;
import com.jet.assignment.repo.RestaurantRepository;

import tools.jackson.databind.JsonNode;

@Service
public class RestaurantServiceImpl implements RestaurantService{

    @Autowired 
    private RestaurantRepository restaurantRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void importRestaurants() {
        String url = "https://uk.api.just-eat.io/discovery/uk/restaurants/enriched/bypostcode/EC4M7RF";

        JsonNode root = restTemplate.getForObject(url, JsonNode.class);

        if (root == null || root.get("restaurants") == null) {
            return;
        }

        List<Restaurant> restaurants = new ArrayList<>();

        for (JsonNode node : root.get("restaurants")) {

            Restaurant r = new Restaurant(
                node.get("id").asLong(),
                node.get("name").asString(),
                node.get("uniqueName").asString()
            );

            // address
            JsonNode address = node.get("address");
            if (address != null) {
                r.setAddress(
                    address.get("city").asString(),
                    address.get("firstLine").asString(),
                    address.get("postalCode").asString()
                );
            }

            // rating
            JsonNode rating = node.get("rating");
            if (rating != null) {
                r.setRating(
                    rating.get("count").asLong(),
                    rating.get("starRating").asInt()
                );
            }

            // cuisines
            JsonNode cuisines = node.get("cuisines");
            if (cuisines != null && cuisines.isArray()) {
                for (JsonNode c : cuisines) {
                    r.addCuisine(new Cuisine(c.get("name").asString(), c.get("uniqueName").asString()));
                }
            }

            restaurants.add(r);
        }

        restaurantRepository.saveAll(restaurants);
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id).orElseThrow(RuntimeException::new);
    }

    @Override
    public List<Restaurant> getRestaurants() {
        return restaurantRepository.findAll();
    }

}

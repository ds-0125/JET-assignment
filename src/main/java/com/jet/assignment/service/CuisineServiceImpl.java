package com.jet.assignment.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.jet.assignment.entity.Cuisine;
import com.jet.assignment.repo.CuisineRepository;

import tools.jackson.databind.JsonNode;

@Service
public class CuisineServiceImpl implements CuisineService {

    @Autowired
    private CuisineRepository cuisineRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void importCuisines() {
        String url = "https://uk.api.just-eat.io/discovery/uk/restaurants/enriched/bypostcode/EC4M7RF";

        JsonNode root = restTemplate.getForObject(url, JsonNode.class);
        JsonNode meta = root.get("metaData");

        if (meta == null || meta.get("cuisineDetails") == null) {
            return;
        }

        List<Cuisine> cuisines = new ArrayList<>();


        for (JsonNode node : meta.get("cuisineDetails")) {
            
            Cuisine c = new Cuisine(
                node.get("name").asString(), 
                node.get("uniqueName").asString(),
                node.get("count").asInt()
            );

            cuisines.add(c);
        }

        cuisineRepository.saveAll(cuisines);
    }

    @Override
    public List<Cuisine> getCuisines() {
        return cuisineRepository.findAll();
    }
}
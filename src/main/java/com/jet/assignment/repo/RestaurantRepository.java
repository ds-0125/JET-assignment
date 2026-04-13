package com.jet.assignment.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jet.assignment.entity.Restaurant;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByCuisines_UniqueName(String uniqueName);
    List<Restaurant> findByNameContainingIgnoreCase(String name);
}

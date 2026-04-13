package com.jet.assignment.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jet.assignment.entity.Cuisine;;

@Repository
public interface CuisineRepository extends JpaRepository<Cuisine, Long> {

    Cuisine findByUniqueName(String uniqueName);
    Cuisine findByName(String name);
}
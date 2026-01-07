package com.qeats.restaurant.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.qeats.restaurant.model.Restaurant;
import com.qeats.restaurant.service.RestaurantService;

import lombok.extern.log4j.Log4j2;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@Log4j2
public class RestaurantController {
    
    @Autowired
    private RestaurantService restaurantService;
    
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@Validated @RequestBody Restaurant request) {
        log.info("POST /api/restaurants - Creating restaurant");
        Restaurant created = restaurantService.createRestaurant(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping("/{restaurantId}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable String restaurantId) {
        log.info("GET /api/restaurants/{}", restaurantId);
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        return ResponseEntity.ok(restaurant);
    }
    
    @GetMapping("/nearby")
    public ResponseEntity<List<Restaurant>> getNearbyRestaurants(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5.0") double radiusKm) {
                
        log.info("GET /api/restaurants/nearby - lat: {}, lon: {}, radius: {}", latitude, longitude, radiusKm);
        List<Restaurant> restaurants = restaurantService.findNearbyRestaurant(latitude, longitude, radiusKm);
        return ResponseEntity.ok(restaurants);
    }
    
    @PutMapping("/{restaurantId}")
    public ResponseEntity<Restaurant> updateRestaurant(
            @PathVariable String restaurantId,
            @Validated @RequestBody Restaurant dto) {
        log.info("PUT /api/restaurants/{}", restaurantId);
        Restaurant updated = restaurantService.updateRestaurant(restaurantId, dto);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Restaurant Service is UP");
    }
}

package com.qeats.restaurant.service;

import com.qeats.restaurant.model.Restaurant;
import com.qeats.restaurant.repository.RestaurantRepository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    public Restaurant getRestaurantById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public Restaurant updateRestaurant(String id, Restaurant updated) {

        Restaurant existing = repository.getById(id);
        existing.setName(updated.getName());
        existing.setCuisine(updated.getCuisine());
        existing.setLocation(updated.getLocation());
        existing.setAddress(updated.getAddress());
        return repository.save(existing);
    }
    @Cacheable(value = "restaurants", key = "#latitude + ':' + #longitude + ':' + #radius")
    public List<Restaurant> findNearbyRestaurant(double lat, double lon, double radiusKm) {
        return repository.findNearby(lon, lat, radiusKm * 1000);
    }
}

package com.qeats.restaurant.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RestaurantClient {

    private final RestTemplate restTemplate;

    @Value("${restaurant.service.url}")
    private String restaurantServiceUrl;

    public RestaurantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void validateRestaurant(String restaurantId) {
        try {
            restTemplate.getForObject(
                restaurantServiceUrl + "/api/restaurants/" + restaurantId,
                Object.class
            );
        } catch (Exception e) {
            throw new RuntimeException("Invalid restaurant ID");
        }
    }
}

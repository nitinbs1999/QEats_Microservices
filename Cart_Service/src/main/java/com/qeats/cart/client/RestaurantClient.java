package com.qeats.cart.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RestaurantClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${restaurant.service.url}")
    private String restaurantServiceUrl;

    public void validateRestaurant(String restaurantId) {
        restTemplate.getForObject(
            restaurantServiceUrl + "/api/restaurants/" + restaurantId,
            Object.class
        );
    }
}

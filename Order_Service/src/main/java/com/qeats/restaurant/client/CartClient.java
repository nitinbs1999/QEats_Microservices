package com.qeats.restaurant.client;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CartClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${cart.service.url}")
    private String cartServiceUrl;

    public Map<String, Integer> getCart(String userId) 
    {
        return restTemplate.getForObject(
            cartServiceUrl + "/api/cart/" + userId,
            Map.class
        );
    }
}

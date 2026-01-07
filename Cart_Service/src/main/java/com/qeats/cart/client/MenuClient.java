package com.qeats.cart.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MenuClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${menu.service.url}")
    private String menuServiceUrl;

    public void validateMenuItem(String itemId) {
        try {
            restTemplate.getForObject(
                menuServiceUrl + "/api/menu/item/" + itemId,
                Object.class
            );
        } catch (Exception e) {
            throw new RuntimeException("Invalid menu item");
        }
    }
}

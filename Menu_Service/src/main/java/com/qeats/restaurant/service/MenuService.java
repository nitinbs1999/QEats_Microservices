package com.qeats.restaurant.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.qeats.restaurant.client.RestaurantClient;
import com.qeats.restaurant.model.MenuItem;
import com.qeats.restaurant.repository.MenuRepository;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private RestaurantClient restaurantClient;

    @Cacheable(value = "menu", key = "#restaurantId")
    public List<MenuItem> getMenuByRestaurant(String restaurantId) {
        return menuRepository.findByRestaurantId(restaurantId);
    }

    public MenuItem addMenuItem(MenuItem item) {
        restaurantClient.validateRestaurant(item.getRestaurantId());
        return menuRepository.save(item);
    }

    @CacheEvict(value = "menu", key = "#item.restaurantId")
    public MenuItem update(MenuItem item) {
        return menuRepository.save(item);
    }

    @CacheEvict(value = "menu", key = "#restaurantId")
    public void delete(String itemId, String restaurantId) {
        menuRepository.deleteById(itemId);
    }
}

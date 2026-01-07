package com.qeats.cart.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.qeats.cart.client.MenuClient;

@Service
public class CartService {

    private static final String CART_PREFIX = "cart:";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private MenuClient menuClient;

    public Map<Object, Object> getCart(String userId) {
        return redisTemplate.opsForHash()
                .entries(CART_PREFIX + userId);
    }

    public void addItem(String userId, String itemId, int qty) {
        menuClient.validateMenuItem(itemId);
        redisTemplate.opsForHash()
                .put(CART_PREFIX + userId, itemId, qty);
    }

    public void updateItem(String userId, String itemId, int qty) {
        redisTemplate.opsForHash()
                .put(CART_PREFIX + userId, itemId, qty);
    }

    public void removeItem(String userId, String itemId) {
        redisTemplate.opsForHash()
                .delete(CART_PREFIX + userId, itemId);
    }

    public void clearCart(String userId) {
        redisTemplate.delete(CART_PREFIX + userId);
    }
}

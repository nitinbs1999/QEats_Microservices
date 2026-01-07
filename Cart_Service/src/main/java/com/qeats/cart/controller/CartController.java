package com.qeats.cart.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.qeats.cart.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    public Map<Object, Object> getCart(@PathVariable String userId) {
        return cartService.getCart(userId);
    }

    @PostMapping("/{userId}/items")
    public void addItem(@PathVariable String userId,
                        @RequestParam String itemId,
                        @RequestParam int qty) {
        cartService.addItem(userId, itemId, qty);
    }

    @PutMapping("/{userId}/items/{itemId}")
    public void updateItem(@PathVariable String userId,
                           @PathVariable String itemId,
                           @RequestParam int qty) {
        cartService.updateItem(userId, itemId, qty);
    }

    @DeleteMapping("/{userId}/items/{itemId}")
    public void removeItem(@PathVariable String userId,
                           @PathVariable String itemId) {
        cartService.removeItem(userId, itemId);
    }

    @DeleteMapping("/{userId}")
    public void clearCart(@PathVariable String userId) {
        cartService.clearCart(userId);
    }
}

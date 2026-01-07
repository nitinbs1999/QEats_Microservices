package com.qeats.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.qeats.restaurant.model.MenuItem;
import com.qeats.restaurant.service.MenuService;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @PostMapping
    public MenuItem add(@RequestBody MenuItem item) {
        return menuService.addMenuItem(item);
    }

    @GetMapping("/{restaurantId}")
    public List<MenuItem> getMenu(@PathVariable String restaurantId) {
        return menuService.getMenuByRestaurant(restaurantId);
    }

    @PutMapping("/{itemId}")
    public MenuItem update(@PathVariable String itemId, @RequestBody MenuItem item) {
        item.setId(itemId);
        return menuService.update(item);
    }

    @DeleteMapping("/{itemId}")
    public void delete(@PathVariable String itemId,
                       @RequestParam String restaurantId) {
        menuService.delete(itemId, restaurantId);
    }
}

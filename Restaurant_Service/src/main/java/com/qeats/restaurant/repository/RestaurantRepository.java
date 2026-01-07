package com.qeats.restaurant.repository;

import com.qeats.restaurant.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface RestaurantRepository extends MongoRepository<Restaurant, String> {

    @Query("{ location: { $nearSphere: { $geometry: { type: 'Point', coordinates: [?0, ?1] }, $maxDistance: ?2 } } }")
    List<Restaurant> findNearby(double longitude, double latitude, double maxDistanceMeters);

    Restaurant getById(String id);
}

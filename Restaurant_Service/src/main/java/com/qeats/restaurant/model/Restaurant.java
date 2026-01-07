package com.qeats.restaurant.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

@Document(collection = "restaurants")
@Data
public class Restaurant {

    @Id
    private String id;

    private String name;
    private String cuisine;

    @GeoSpatialIndexed(type = org.springframework.data.mongodb.core.index.GeoSpatialIndexType.GEO_2DSPHERE)
    private GeoJsonPoint location;

    private Address address;

    // getters & setters
}

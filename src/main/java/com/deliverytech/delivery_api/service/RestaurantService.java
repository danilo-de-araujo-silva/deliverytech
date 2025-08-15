package com.deliverytech.delivery_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface RestaurantService {

    public List<RestaurantDTO> getAllRestaurants();

    public List<RestaurantDTO> findAll();
}

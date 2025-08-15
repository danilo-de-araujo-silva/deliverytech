package com.deliverytech.delivery_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliverytech.delivery_api.service.RestaurantDTO;
import com.deliverytech.delivery_api.service.RestaurantService;

@RestController
public class RestaurantController {
    private RestaurantService restaurantService;
 
    @RequestMapping("/api/restaurantes")
    public List<RestaurantDTO> listRestaurants() {
        return restaurantService.findAll();
    }
}

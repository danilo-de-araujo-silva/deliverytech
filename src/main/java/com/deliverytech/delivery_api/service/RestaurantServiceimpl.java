package com.deliverytech.delivery_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverytech.delivery_api.entity.Restaurant;

@Service
public class RestaurantServiceimpl {
    @Autowired
    private IRestaurantRepository repository;
    @Autowired
    public RestaurantServiceimpl(IRestaurantRepository restaurantRepository) {
        super();
        this.repository = restaurantRepository;
    }
    private RestaurantDTO ConvertEntityToDTO(Restaurant entity)
{
    RestaurantDTO dto = new RestaurantDTO();
    dto.setName(entity.getNome());
    dto.setDescription((entity.getDescricao()));
    return dto;
}
    public List<RestaurantDTO> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }
}

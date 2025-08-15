package com.deliverytech.delivery_api.repository;

import com.deliverytech.delivery_api.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRestaurantRepository extends JpaRepository<Restaurant, Long> {

}

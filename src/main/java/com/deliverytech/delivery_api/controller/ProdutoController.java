package com.deliverytech.delivery_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliverytech.delivery_api.dto.ProdutoDto;
import com.deliverytech.delivery_api.service.ProdutoService;
import com.deliverytech.delivery_api.service.ProdutoServiceimpl;
import com.deliverytech.delivery_api.service.RestaurantDTO;

@RestController

public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

@RequestMapping("/api/restaurantes")
    public List<ProdutoDto> listRestaurants() {
        return null; produtoService.findAll();
    }


}

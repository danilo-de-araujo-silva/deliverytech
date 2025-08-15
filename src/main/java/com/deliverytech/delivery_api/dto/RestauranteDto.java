package com.deliverytech.delivery_api.dto;

import lombok.Data;

@Data


public class RestauranteDto {
      private String description;
      private String name;

      public void RestaurantDto(String nome, String descricao) {
        this.name = nome;
        this.description = descricao;
    }
   
    @Override
    public String toString() {
        String nome = null;
        String descricao = null;
        return "RestaurantDTO{" +
               "nome='" + nome + '\'' +
               ", descricao='" + descricao + '\'' +
               '}';
    }
}

package com.deliverytech.delivery_api.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name ="restaurante")   

public class Restaurant {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private long id;
    private String nome;
    @Colunm(nome = "descricao_local")
    private String descricao;   
    @OneToMany(mappedBy = "restaurante")
    private List<Produto> produtos;
    
 
}

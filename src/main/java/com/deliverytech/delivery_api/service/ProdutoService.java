package com.deliverytech.delivery_api.service;

import com.deliverytech.delivery_api.dto.ProdutoDto;


public interface ProdutoService {
    public ProdutoDto cadastrarProduto(ProdutoDto produtoDto);
    public list<ProdutoDto> buscarProdutoPorRestaurante(Long restauranteId);
    public ProdutoDto buscarProdutoPorID(Long id);
    public ProdutoDto atualizarProduto( Long id, produtoDto produtoDto);
    ProdutoDto atualizarProduto(Long id, ProdutoDto dto);


}

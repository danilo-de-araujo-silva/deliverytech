package com.deliverytech.delivery_api.service;
import org.modelmapper.ModelMapper;
import java.util.List;

import org.springframework.stereotype.Service;

import com.deliverytech.delivery_api.dto.ProdutoDto;

@Service
public class ProdutoServiceimpl implements ProdutoService {

    private final ModelMapper modelMapper = new ModelMapper();

    public List<ProdutoDto> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public ProdutoDto cadastrarProduto(ProdutoDto produtoDto) {
        Produto produto= modelMapper.map(produtoDto, Produto.class);

    @Override
    public list<ProdutoDto> buscarProdutoPorRestaurante(Long restauranteId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarProdutoPorRestaurante'");
    }

    @Override
    public ProdutoDto buscarProdutoPorID(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarProdutoPorID'");
    }

    @Override
    public ProdutoDto atualizarProduto(Long id, produtoDto produtoDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atualizarProduto'");
    }

    @Override
    public ProdutoDto atualizarProduto(Long id, ProdutoDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atualizarProduto'");
    }

}

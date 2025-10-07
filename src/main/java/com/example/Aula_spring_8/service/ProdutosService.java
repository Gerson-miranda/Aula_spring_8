package com.example.Aula_spring_8.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Aula_spring_8.model.ProdutosModel;
import com.example.Aula_spring_8.repository.ProdutosRepository;

@Service
public class ProdutosService {

    @Autowired
    private ProdutosRepository produtosRepository;

    public List<ProdutosModel> listarTodos() {
        return produtosRepository.findAll();
    }

    public ProdutosModel salvar(ProdutosModel produto) {
        if (produtosRepository.findById(produto.getId()).isPresent()) {
            throw new RuntimeException("Id já existente");
        }
        return produtosRepository.save(produto);
    }

    public ProdutosModel atualizar(UUID id, ProdutosModel produto) {
        if (!produtosRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado");
        }
        produto.setId(id);
        return produtosRepository.save(produto);
    }

    public void deletar(UUID id) {
        if (!produtosRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado");
        }
        produtosRepository.deleteById(id);
    }
}

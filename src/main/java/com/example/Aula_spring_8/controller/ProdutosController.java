package com.example.Aula_spring_8.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Aula_spring_8.model.ProdutosModel;

import com.example.Aula_spring_8.service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    @Autowired
    private ProdutosService produtosService;

    @GetMapping
    public List<ProdutosModel> listarTodos() {
        return produtosService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> salvarProdutos(@RequestBody ProdutosModel produto) {
        ProdutosModel novoProduto = produtosService.salvar(produto);
        return ResponseEntity.ok(Map.of("message", "Produto salvo com sucesso", "produto", novoProduto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizarProduto(@PathVariable UUID id, @RequestBody ProdutosModel produto) {
        try {
            produtosService.atualizar(id, produto);
            return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                Map.of("mensagem", "Produto atualizado com sucesso!")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                Map.of("erro", e.getMessage())
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletarProduto(@PathVariable UUID id) {
        try {
            produtosService.deletar(id);
            return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                Map.of("mensagem", "Produto excluído com sucesso!")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                Map.of("erro", e.getMessage())
            );
        }
    }

}

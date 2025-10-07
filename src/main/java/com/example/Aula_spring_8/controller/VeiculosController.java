package com.example.Aula_spring_8.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.Map;
import java.util.UUID;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Aula_spring_8.service.VeiculosService;
import com.example.Aula_spring_8.model.VeiculosModel;

@RestController
@RequestMapping("/veiculos")
public class VeiculosController {

    @Autowired
    private VeiculosService veiculosService;

    @GetMapping

    public java.util.List<VeiculosModel> listarTodos() {
        return veiculosService.listarTodos();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizarVeiculo(@PathVariable UUID id, @RequestBody VeiculosModel veiculo) {
        try {
            veiculosService.atualizar(id, veiculo);
            return ResponseEntity.status(HttpStatus.OK).body(
                Map.of("mensagem", "Veículo atualizado com sucesso!")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of("erro", e.getMessage())
            );
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletarVeiculo(@PathVariable UUID id) {
        try {
            veiculosService.deletar(id);
            return ResponseEntity.status(HttpStatus.OK).body(
                Map.of("mensagem", "Veículo excluído com sucesso!")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of("erro", e.getMessage())
            );
        }
    }
}

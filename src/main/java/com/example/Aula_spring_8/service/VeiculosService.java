package com.example.Aula_spring_8.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Aula_spring_8.model.VeiculosModel;
import com.example.Aula_spring_8.repository.VeiculosRepository;

@Service
public class VeiculosService {

    @Autowired
    private VeiculosRepository veiculosRepository;

    public List<VeiculosModel> listarTodos() {
        return veiculosRepository.findAll();
    }

    public VeiculosModel salvar(VeiculosModel veiculo) {
        if (veiculosRepository.findByModelo(veiculo.getModelo()).isPresent()) {
            throw new RuntimeException("modelo já existente");
        }
        return veiculosRepository.save(veiculo);
    }

    public VeiculosModel atualizar(UUID id, VeiculosModel veiculo) {
        if (!veiculosRepository.existsById(id)) {
            throw new RuntimeException("Veículo não encontrado");
        }
        veiculo.setId(id);
        return veiculosRepository.save(veiculo);
    }

    public void deletar(UUID id) {
        if (!veiculosRepository.existsById(id)) {
            throw new RuntimeException("Veículo não encontrado");
        }
        veiculosRepository.deleteById(id);
    }
}

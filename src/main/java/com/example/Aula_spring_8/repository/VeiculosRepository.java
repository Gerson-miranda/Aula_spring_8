package com.example.Aula_spring_8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.Aula_spring_8.model.VeiculosModel;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface VeiculosRepository extends JpaRepository< VeiculosModel, UUID> {
    Optional<VeiculosModel> findByModelo(String  modelo);
}

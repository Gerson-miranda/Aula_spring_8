package com.example.Aula_spring_8.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Aula_spring_8.model.ProdutosModel;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface ProdutosRepository  extends JpaRepository< ProdutosModel, UUID> {   

    Optional<ProdutosModel> findById(UUID id);
}

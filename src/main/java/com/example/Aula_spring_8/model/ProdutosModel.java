package com.example.Aula_spring_8.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "TAB_produtos")
public class ProdutosModel {

    @Id @GeneratedValue(strategy = GenerationType.UUID)@Column(updatable = false, nullable = true)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String preco;

    @Column(nullable = false)
    private String quantidade;
}

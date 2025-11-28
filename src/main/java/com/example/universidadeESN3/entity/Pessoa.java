package com.example.universidadeESN3.entity;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class Pessoa {

    private String nome;
    private Long matricula;

    @Enumerated(EnumType.STRING)
    private Genero genero;
}
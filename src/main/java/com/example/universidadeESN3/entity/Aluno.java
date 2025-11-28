package com.example.universidadeESN3.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A matrícula é obrigatória.")
    @Column(unique = true)
    private Long matricula;

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    @NotNull(message = "O gênero é obrigatório.")
    @Enumerated(EnumType.STRING)
    private Genero genero;

    private Boolean active;

    @PrePersist
    public void prePersist() {
        if (active == null) {
            active = true;
        }
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", matricula=" + matricula +
                ", nome='" + nome + '\'' +
                ", genero=" + genero +
                ", active=" + active +
                '}';
    }
}
package com.educa.academico.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "tb_turma")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String codigo;

    // Um professor pode estar em mais de uma turma
    @ManyToOne
    @JoinColumn(name = "professor_id", nullable = false)
    private Usuario professor;
}
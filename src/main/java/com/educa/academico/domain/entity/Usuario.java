package com.educa.academico.domain.entity;

import com.educa.academico.domain.enums.Perfil;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_usuario")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Perfil perfil;

    // Relacionamento Aluno -> Responsável (Apenas se perfil == ALUNO)
    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private Usuario responsavel;
}
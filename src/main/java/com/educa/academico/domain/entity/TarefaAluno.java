package com.educa.academico.domain.entity;

import com.educa.academico.domain.enums.StatusTarefa;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_tarefa_aluno")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TarefaAluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tarefa_id", nullable = false)
    private Tarefa tarefa;

    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Usuario aluno;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusTarefa status; // PENDENTE ou CONCLUIDA
}

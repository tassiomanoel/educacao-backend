package com.educa.academico.dto;

import com.educa.academico.domain.entity.Tarefa;
import java.time.LocalDate;

import com.educa.academico.domain.entity.Tarefa;
import com.educa.academico.domain.entity.TarefaAluno;
import java.time.LocalDate;

public record TarefaDTO(
        Long id,
        String titulo,
        String descricao,
        String disciplina,
        LocalDate dataEntrega,
        LocalDate dataCriacao,
        String status,
        Long turmaId,
        String etapaEducacao
) {
    public static TarefaDTO fromEntity(Tarefa tarefa) {
        if (tarefa == null) return null;

        return new TarefaDTO(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.getDisciplina(),
                tarefa.getDataEntrega(),
                tarefa.getDataCriacao(),
                tarefa.getStatus() != null ? tarefa.getStatus().name() : "EM_ABERTO",
                tarefa.getTurma() != null ? tarefa.getTurma().getId() : null,
                null
        );
    }

    public static TarefaDTO fromTarefaAluno(TarefaAluno ta) {
        if (ta == null || ta.getTarefa() == null) return null;

        Tarefa t = ta.getTarefa();
        return new TarefaDTO(
                t.getId(),
                t.getTitulo(),
                t.getDescricao(),
                t.getDisciplina(),
                t.getDataEntrega(),
                t.getDataCriacao(),
                ta.getStatus() != null ? ta.getStatus().name() : "EM_ABERTO",
                t.getTurma() != null ? t.getTurma().getId() : null,
                ta.getAluno().getEtapaEducacao().getTitle()
        );
    }
}
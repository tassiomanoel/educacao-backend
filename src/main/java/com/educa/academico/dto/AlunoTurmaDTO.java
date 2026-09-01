package com.educa.academico.dto;

public record AlunoTurmaDTO(
        Long id,
        String nome,
        String email,
        String etapaEducacao,
        boolean vinculado // Indica se o aluno pertence à turma do professor
) {}
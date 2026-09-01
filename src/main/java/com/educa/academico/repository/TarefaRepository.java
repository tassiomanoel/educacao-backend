package com.educa.academico.repository;

import com.educa.academico.domain.entity.Tarefa;
import com.educa.academico.domain.entity.TarefaAluno;
import com.educa.academico.domain.enums.StatusTarefa;
import com.educa.academico.dto.TarefaDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends ListaTarefasCurso<Tarefa, Long> {

    @Query("SELECT ta FROM TarefaAluno ta " +
            "JOIN FETCH ta.tarefa t " +
            "LEFT JOIN FETCH t.turma " +
            "JOIN FETCH ta.aluno a " +
            "WHERE a.id = :alunoId")
    List<TarefaAluno> findTarefasByAlunoId(@Param("alunoId") Long alunoId);

    List<Tarefa> findByTurmaId(Long turmaId);

    List<Tarefa> findByTurmaIdAndStatus(Long turmaId, StatusTarefa status);

    Long countByTurmaIdAndStatus(Long turmaId, StatusTarefa status);
}
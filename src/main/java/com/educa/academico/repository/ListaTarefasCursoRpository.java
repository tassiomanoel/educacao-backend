package com.educa.academico.repository;

import com.educa.academico.domain.entity.Tarefa;
import com.educa.academico.domain.enums.StatusTarefa;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListaTarefasCursoRpository extends ListCrudRepository<Tarefa, Long> {

    List<Tarefa> findByTurmaId(Long turmaId);

    List<Tarefa> findByTurmaIdAndStatus(Long turmaId, StatusTarefa status);

    Long countByTurmaIdAndStatus(Long turmaId, StatusTarefa status);
}
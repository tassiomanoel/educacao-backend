package com.educa.academico.repository;

import com.educa.academico.domain.entity.TarefaAluno;
import com.educa.academico.domain.enums.StatusTarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaAlunoRepository extends JpaRepository<TarefaAluno, Long> {
    List<TarefaAluno> findByAlunoIdAndStatus(Long alunoId, StatusTarefa status);
    List<TarefaAluno> findByAlunoId(Long alunoId);
}

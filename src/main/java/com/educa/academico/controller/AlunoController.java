package com.educa.academico.controller;

import com.educa.academico.domain.entity.TarefaAluno;
import com.educa.academico.domain.enums.StatusTarefa;
import com.educa.academico.repository.TarefaAlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aluno")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AlunoController {

    private final TarefaAlunoRepository tarefaAlunoRepository;

    @GetMapping("/{alunoId}/tarefas")
    public ResponseEntity<List<TarefaAluno>> getTarefasPorStatus(
            @PathVariable Long alunoId,
            @RequestParam StatusTarefa status) {
        return ResponseEntity.ok(tarefaAlunoRepository.findByAlunoIdAndStatus(alunoId, status));
    }

    @PutMapping("/tarefas/{tarefaAlunoId}/concluir")
    public ResponseEntity<Void> concluirTarefa(@PathVariable Long tarefaAlunoId) {
        var item = tarefaAlunoRepository.findById(tarefaAlunoId).orElseThrow();
        item.setStatus(StatusTarefa.CONCLUIDA);
        tarefaAlunoRepository.save(item);
        return ResponseEntity.noContent().build();
    }
}

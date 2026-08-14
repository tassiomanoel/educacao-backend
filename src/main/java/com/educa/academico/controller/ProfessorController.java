package com.educa.academico.controller;

import com.educa.academico.domain.entity.Tarefa;
import com.educa.academico.domain.entity.Turma;
import com.educa.academico.repository.TarefaRepository;
import com.educa.academico.repository.TurmaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professor")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProfessorController {

    private final TurmaRepository turmaRepository;
    private final TarefaRepository tarefaRepository;

    @GetMapping("/{professorId}/turmas")
    public ResponseEntity<List<Turma>> getMinhasTurmas(@PathVariable Long professorId) {
        return ResponseEntity.ok(turmaRepository.findByProfessorId(professorId));
    }

    @PostMapping("/tarefas")
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        return ResponseEntity.ok(tarefaRepository.save(tarefa));
    }
}
package com.educa.academico.controller;

import com.educa.academico.dto.AlunoTurmaDTO;
import com.educa.academico.dto.TarefaDTO;
import com.educa.academico.service.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professor")
@CrossOrigin(origins = "*")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    // CRUD Tarefas
    @GetMapping("/turma/{turmaId}/tarefas")
    public ResponseEntity<List<TarefaDTO>> listarTarefas(@PathVariable Long turmaId) {
        return ResponseEntity.ok(professorService.listarTarefasPorTurma(turmaId));
    }

    @PostMapping("/tarefa")
    public ResponseEntity<TarefaDTO> criarTarefa(@RequestBody TarefaDTO dto) {
        return ResponseEntity.ok(professorService.criarTarefa(dto));
    }

    @PutMapping("/tarefa/{id}")
    public ResponseEntity<TarefaDTO> atualizarTarefa(@PathVariable Long id, @RequestBody TarefaDTO dto) {
        return ResponseEntity.ok(professorService.atualizarTarefa(id, dto));
    }

    @DeleteMapping("/tarefa/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        professorService.deletarTarefa(id);
        return ResponseEntity.noContent().build();
    }

    // Gestão de Alunos
    @GetMapping("/turma/{turmaId}/alunos")
    public ResponseEntity<List<AlunoTurmaDTO>> listarAlunosComVinculo(@PathVariable Long turmaId) {
        return ResponseEntity.ok(professorService.listarAlunosComVinculo(turmaId));
    }

    @PostMapping("/turma/{turmaId}/aluno/{alunoId}/vincular")
    public ResponseEntity<Void> vincularAluno(@PathVariable Long turmaId, @PathVariable Long alunoId) {
        professorService.vincularAluno(turmaId, alunoId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/aluno/{alunoId}/desvincular")
    public ResponseEntity<Void> desvincularAluno(@PathVariable Long alunoId) {
        professorService.desvincularAluno(alunoId);
        return ResponseEntity.ok().build();
    }
}
package com.educa.academico.controller;

import com.educa.academico.domain.entity.Aluno;
import com.educa.academico.dto.DashboardAlunoDTO;
import com.educa.academico.repository.AlunoRepository;
import com.educa.academico.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alunos")
@CrossOrigin(origins = "http://localhost:4200")
public class AlunoController {

    private final AlunoRepository repository;
    private final AlunoService alunoService;

    public AlunoController(AlunoRepository repository, AlunoService alunoService) {
        this.repository = repository;
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<Aluno> criar(@RequestBody Aluno aluno) {
        return ResponseEntity.ok(repository.save(aluno));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dashboard/{usuarioId}")
    public ResponseEntity<DashboardAlunoDTO> getDashboard(@PathVariable Long usuarioId) {
        DashboardAlunoDTO dto = alunoService.buscarDashboardPorUsuario(usuarioId);
        return ResponseEntity.ok(dto);
    }
}

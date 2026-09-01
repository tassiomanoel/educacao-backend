package com.educa.academico.service;

import com.educa.academico.domain.entity.*;
import com.educa.academico.domain.enums.StatusTarefa;
import com.educa.academico.dto.AlunoTurmaDTO;
import com.educa.academico.dto.TarefaDTO;
import com.educa.academico.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfessorService {

    private final TarefaRepository tarefaRepository;
    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;
    private final TarefaAlunoRepository tarefaAlunoRepository;

    public ProfessorService(TarefaRepository tarefaRepository,
                            AlunoRepository alunoRepository,
                            TurmaRepository turmaRepository,
                            TarefaAlunoRepository tarefaAlunoRepository) {
        this.tarefaRepository = tarefaRepository;
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
        this.tarefaAlunoRepository = tarefaAlunoRepository;
    }

    public List<TarefaDTO> listarTarefasPorTurma(Long turmaId) {
        return tarefaRepository.findByTurmaId(turmaId).stream()
                .map(TarefaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public TarefaDTO criarTarefa(TarefaDTO dto) {
        Turma turma = turmaRepository.findById(dto.turmaId())
                .orElseThrow(() -> new RuntimeException("Turma não encontrada"));

        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.titulo());
        tarefa.setDescricao(dto.descricao());
        tarefa.setDisciplina(dto.disciplina());
        tarefa.setDataEntrega(dto.dataEntrega());
        tarefa.setTurma(turma);

        Tarefa salva = tarefaRepository.save(tarefa);

        // Associa a tarefa criada a todos os alunos atualmente matriculados na turma
        List<Aluno> alunosDaTurma = alunoRepository.findByTurmaId(turma.getId());

        List<TarefaAluno> relacoes = alunosDaTurma.stream().map(aluno -> {
            TarefaAluno ta = new TarefaAluno();
            ta.setTarefa(salva);
            ta.setAluno(aluno);
            ta.setStatus(StatusTarefa.PENDENTE);
            return ta;
        }).collect(Collectors.toList());

        tarefaAlunoRepository.saveAll(relacoes);

        return TarefaDTO.fromEntity(salva);
    }

    public TarefaDTO atualizarTarefa(Long id, TarefaDTO dto) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        tarefa.setTitulo(dto.titulo());
        tarefa.setDescricao(dto.descricao());
        tarefa.setDisciplina(dto.disciplina());
        tarefa.setDataEntrega(dto.dataEntrega());

        return TarefaDTO.fromEntity(tarefaRepository.save(tarefa));
    }

    public void deletarTarefa(Long id) {
        tarefaRepository.deleteById(id);
    }

    public List<AlunoTurmaDTO> listarAlunosComVinculo(Long turmaId) {
        List<Aluno> todosAlunos = alunoRepository.findAll();

        return todosAlunos.stream().map(aluno -> {
            boolean pertenceATurma = aluno.getTurma() != null && aluno.getTurma().getId().equals(turmaId);
            String etapa = aluno.getEtapaEducacao() != null ? aluno.getEtapaEducacao().getTitle() : "Não informada";

            // AJUSTE AQUI: se o email estiver dentro da entidade Usuario vinculada ao Aluno, use aluno.getUsuario().getEmail()
            String email = extrairEmail(aluno);

            return new AlunoTurmaDTO(
                    aluno.getId(),
                    aluno.getNome(),
                    email,
                    etapa,
                    pertenceATurma
            );
        }).collect(Collectors.toList());
    }

    @Transactional
    public void vincularAluno(Long turmaId, Long alunoId) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        Turma turma = turmaRepository.findById(turmaId)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada"));

        aluno.setTurma(turma);
        alunoRepository.save(aluno);
    }

    @Transactional
    public void desvincularAluno(Long alunoId) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        aluno.setTurma(null);
        alunoRepository.save(aluno);
    }

    private String extrairEmail(Aluno aluno) {
        // Se a entidade Aluno tiver o getter direto: return aluno.getEmail();
        // Se o email ficar na relação com Usuario:
        return aluno.getUsuario() != null ? aluno.getUsuario().getEmail() : null;
    }
}
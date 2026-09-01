package com.educa.academico.service;


import com.educa.academico.domain.entity.TarefaAluno;
import com.educa.academico.domain.entity.Usuario;
import com.educa.academico.domain.enums.StatusTarefa;
import com.educa.academico.dto.DashboardAlunoDTO;
import com.educa.academico.dto.TarefaDTO;
import com.educa.academico.repository.TarefaRepository;
import com.educa.academico.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    private final UsuarioRepository usuarioRepository;
    private final TarefaRepository tarefaRepository;

    public AlunoService(UsuarioRepository usuarioRepository, TarefaRepository tarefaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tarefaRepository = tarefaRepository;
    }

    public DashboardAlunoDTO buscarDashboardPorUsuario(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + usuarioId));

        List<TarefaAluno> tarefasAluno = tarefaRepository.findTarefasByAlunoId(usuarioId);

        List<TarefaDTO> todasTarefasDoAluno = tarefasAluno.stream()
                .map(TarefaDTO::fromTarefaAluno)
                .collect(Collectors.toList());

        long totalConcluidas = todasTarefasDoAluno.stream()
                .filter(t -> StatusTarefa.CONCLUIDA.name().equals(t.status()))
                .count();

        String etapaEducacao = todasTarefasDoAluno.stream()
                .map(TarefaDTO::etapaEducacao)
                .findFirst()
                .orElse("Etapa não informada");

        long totalGeral = todasTarefasDoAluno.size();
        int frequenciaCalculada = totalGeral > 0
                ? (int) Math.round(((double) totalConcluidas / totalGeral) * 100)
                : 100;

        return new DashboardAlunoDTO(
                usuario.getNome(),
                etapaEducacao,
                totalConcluidas,
                frequenciaCalculada,
                todasTarefasDoAluno
        );
    }
}

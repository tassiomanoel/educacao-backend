package com.educa.academico.dto;

import java.util.List;

public class DashboardAlunoDTO {
    private String nomeAluno;
    private String etapaEducacao;
    private Long totalTarefasConcluidas;
    private Integer frequenciaPorcentagem;
    private List<TarefaDTO> tarefasPendentes;

    public DashboardAlunoDTO() {}

    public DashboardAlunoDTO(String nomeAluno, String etapaEducacao, Long totalTarefasConcluidas, Integer frequenciaPorcentagem, List<TarefaDTO> tarefasPendentes) {
        this.nomeAluno = nomeAluno;
        this.etapaEducacao = etapaEducacao;
        this.totalTarefasConcluidas = totalTarefasConcluidas;
        this.frequenciaPorcentagem = frequenciaPorcentagem;
        this.tarefasPendentes = tarefasPendentes;
    }

    // Getters e Setters
    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }

    public String getEtapaEducacao() { return etapaEducacao; }
    public void setEtapaEducacao(String etapaEducacao) { this.etapaEducacao = etapaEducacao; }

    public Long getTotalTarefasConcluidas() { return totalTarefasConcluidas; }
    public void setTotalTarefasConcluidas(Long totalTarefasConcluidas) { this.totalTarefasConcluidas = totalTarefasConcluidas; }

    public Integer getFrequenciaPorcentagem() { return frequenciaPorcentagem; }
    public void setFrequenciaPorcentagem(Integer frequenciaPorcentagem) { this.frequenciaPorcentagem = frequenciaPorcentagem; }

    public List<TarefaDTO> getTarefasPendentes() { return tarefasPendentes; }
    public void setTarefasPendentes(List<TarefaDTO> tarefasPendentes) { this.tarefasPendentes = tarefasPendentes; }
}
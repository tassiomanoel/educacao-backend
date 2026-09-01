package com.educa.academico.domain.enums;

public enum StatusTarefa {
    PENDENTE("Pendente"),
    EM_ABERTO("Em Aberto"),
    CONCLUIDA("Concluída"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusTarefa(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
package com.educa.academico.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EducationStage {

    // 1. Educação Infantil
    CRECHE("Creche (Educação Infantil)", "Foco na base do desenvolvimento da criança.", 0, 3, 3),
    PRE_ESCOLA("Pré-escola (Educação Infantil)", "Foco na base do desenvolvimento da criança.", 4, 5, 2),

    // 2. Ensino Fundamental
    FUNDAMENTAL_ANOS_INICIAIS("Ensino Fundamental - Anos Iniciais", "Dividido em anos iniciais; obrigatório para a formação básica.", 6, 10, 5),
    FUNDAMENTAL_ANOS_FINAIS("Ensino Fundamental - Anos Finais", "Dividido em anos finais; obrigatório para a formação básica.", 11, 14, 4),

    // 3. Ensino Médio
    ENSINO_MEDIO("Ensino Médio", "Etapa final da educação básica.", 15, 17, 3);

    private final String title;
    private final String description;
    private final int minAgeYears;
    private final int maxAgeYears;
    private final int minDurationYears;

    EducationStage(String title, String description, int minAgeYears, int maxAgeYears, int minDurationYears) {
        this.title = title;
        this.description = description;
        this.minAgeYears = minAgeYears;
        this.maxAgeYears = maxAgeYears;
        this.minDurationYears = minDurationYears;
    }

    @JsonValue
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getMinAgeYears() { return minAgeYears; }
    public int getMaxAgeYears() { return maxAgeYears; }
    public int getMinDurationYears() { return minDurationYears; }

    // Helper para sugerir a etapa adequada com base na idade da criança
    public static EducationStage fromAge(int age) {
        for (EducationStage stage : values()) {
            if (age >= stage.minAgeYears && age <= stage.maxAgeYears) {
                return stage;
            }
        }
        return null;
    }

    // Mapeador flexível que aceita o texto antigo/legado do banco e converte para o Enum correto
    @JsonCreator
    public static EducationStage fromValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        // Depara para entradas do banco que usam termos antigos/alternativos
        if (value.equalsIgnoreCase("Ensino Fundamental I")) {
            return FUNDAMENTAL_ANOS_INICIAIS;
        }
        if (value.equalsIgnoreCase("Ensino Fundamental II")) {
            return FUNDAMENTAL_ANOS_FINAIS;
        }

        for (EducationStage stage : values()) {
            if (stage.name().equalsIgnoreCase(value) || stage.title.equalsIgnoreCase(value)) {
                return stage;
            }
        }

        throw new IllegalArgumentException("Estágio de educação desconhecido: " + value);
    }
}

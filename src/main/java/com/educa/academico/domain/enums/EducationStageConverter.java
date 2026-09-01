package com.educa.academico.domain.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class EducationStageConverter implements AttributeConverter<EducationStage, String> {

    @Override
    public String convertToDatabaseColumn(EducationStage attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getTitle();
    }

    @Override
    public EducationStage convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return null;
        }

        // De-para para mapear valores antigos do banco
        if (dbData.equalsIgnoreCase("Ensino Fundamental I")) {
            return EducationStage.FUNDAMENTAL_ANOS_INICIAIS;
        }
        if (dbData.equalsIgnoreCase("Ensino Fundamental II")) {
            return EducationStage.FUNDAMENTAL_ANOS_FINAIS;
        }

        for (EducationStage stage : EducationStage.values()) {
            if (stage.name().equalsIgnoreCase(dbData) || stage.getTitle().equalsIgnoreCase(dbData)) {
                return stage;
            }
        }

        return null; // ou retorne um valor padrão se preferir
    }
}

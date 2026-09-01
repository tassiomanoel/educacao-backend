package com.educa.academico.dto;

import com.educa.academico.domain.enums.Perfil;

public record LoginResponseDTO(
        Long id,
        String nome,
        String email,
        Perfil perfil,
        String token
) {}
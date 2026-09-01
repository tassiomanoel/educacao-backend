package com.educa.academico.dto;

public record LoginRequestDTO(
        String email,
        String senha,
        String perfil
) {}
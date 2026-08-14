package com.educa.academico.service;

import com.educa.academico.domain.entity.Usuario;
import com.educa.academico.domain.enums.Perfil;
import com.educa.academico.dto.LoginRequestDTO;
import com.educa.academico.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario autenticar(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // Se você não estiver usando Spring Security com BCrypt ainda, validação simples:
        if (!usuario.getSenha().equals(dto.senha())) {
            throw new RuntimeException("Senha inválida");
        }

        return usuario;
    }

    public List<Usuario> listarPorPerfil(Perfil perfil) {
        return usuarioRepository.findByPerfil(perfil);
    }

    public List<Usuario> listarPorResponsavel(Long responsavelId) {
        return usuarioRepository.findByResponsavelId(responsavelId);
    }
}

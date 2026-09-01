package com.educa.academico.service;

import com.educa.academico.domain.entity.Usuario;
import com.educa.academico.domain.enums.Perfil;
import com.educa.academico.dto.LoginRequestDTO;
import com.educa.academico.dto.LoginResponseDTO;
import com.educa.academico.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public LoginResponseDTO autenticar(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!usuario.getSenha().equals(dto.senha())) {
            throw new RuntimeException("Senha inválida");
        }

        // Gera um token temporário (UUID) para devolver ao front-end
        String tokenSimulado = "Bearer " + UUID.randomUUID().toString();

        return new LoginResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                tokenSimulado
        );
    }

    public void logout(String token) {
        // No modelo sem estado (stateless), o logout é tratado no Front destruindo o token.
        // Aqui no Back fica pronto caso adicione futuramente uma blacklist de tokens no Redis/DB.
    }

    public List<Usuario> listarPorPerfil(Perfil perfil) {
        return usuarioRepository.findByPerfil(perfil);
    }

    public List<Usuario> listarPorResponsavel(Long responsavelId) {
        return usuarioRepository.findByResponsavelId(responsavelId);
    }
}

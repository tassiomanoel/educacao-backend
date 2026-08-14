package com.educa.academico.repository;

import com.educa.academico.domain.entity.Usuario;
import com.educa.academico.domain.enums.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByPerfil(Perfil perfil);
    List<Usuario> findByResponsavelId(Long responsavelId);
}

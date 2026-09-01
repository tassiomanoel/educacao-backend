package com.educa.academico.controller;

import com.educa.academico.domain.entity.Usuario;
import com.educa.academico.domain.enums.Perfil;
import com.educa.academico.dto.LoginRequestDTO;
import com.educa.academico.dto.LoginResponseDTO;
import com.educa.academico.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth") // Ajustado para /api/auth
@CrossOrigin(origins = "http://localhost:4200") // Libera o Angular local
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        LoginResponseDTO response = usuarioService.autenticar(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        usuarioService.logout(token);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/perfil/{perfil}")
    public ResponseEntity<List<Usuario>> buscarPorPerfil(@PathVariable Perfil perfil) {
        return ResponseEntity.ok(usuarioService.listarPorPerfil(perfil));
    }

    @GetMapping("/responsavel/{responsavelId}")
    public ResponseEntity<List<Usuario>> buscarPorResponsavel(@PathVariable Long responsavelId) {
        return ResponseEntity.ok(usuarioService.listarPorResponsavel(responsavelId));
    }
}
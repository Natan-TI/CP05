package br.com.fiap3esr.spring_boot_project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import br.com.fiap3esr.spring_boot_project.domain.usuario.ChangePasswordRequest;
import br.com.fiap3esr.spring_boot_project.domain.usuario.Usuario;
import br.com.fiap3esr.spring_boot_project.services.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PutMapping("/senha")
    public ResponseEntity<?> alterarSenha(@RequestBody @Valid ChangePasswordRequest req, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();
        try {
            service.changeOwnPassword(usuario.getId(), req.currentPassword(), req.newPassword());
            return ResponseEntity.ok("Senha alterada com sucesso!");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}

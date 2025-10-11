package br.com.fiap3esr.spring_boot_project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap3esr.spring_boot_project.domain.usuario.ChangePasswordRequest;
import br.com.fiap3esr.spring_boot_project.services.UsuarioService;

@RestController
@RequestMapping("/users/me")
public class UserSelfController {

    private final UsuarioService service;

    public UserSelfController(UsuarioService service) { this.service = service; }

    @PutMapping("/password")
    public ResponseEntity<Void> changePassword(@AuthenticationPrincipal(expression = "id") Long userId,
                                               @RequestBody ChangePasswordRequest req) {
        service.changeOwnPassword(userId, req.currentPassword(), req.newPassword());
        return ResponseEntity.noContent().build();
    }
}

package br.com.fiap3esr.spring_boot_project.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap3esr.spring_boot_project.domain.usuario.LoginRequest;
import br.com.fiap3esr.spring_boot_project.domain.usuario.TokenResponse;
import br.com.fiap3esr.spring_boot_project.services.AuthService;

@RestController
public class AutenticacaoController {
    
    @Autowired
    private AuthService auth;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest body) {
        String token = auth.login(body.email(), body.senha());
        return ResponseEntity.ok(new TokenResponse(token));
    }
    
    @GetMapping("/whoami")
    public ResponseEntity<?> whoami() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(Map.of(
            "user", auth.getName(),
            "roles", auth.getAuthorities()
        ));
    }

}
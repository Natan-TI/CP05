package br.com.fiap3esr.spring_boot_project.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import br.com.fiap3esr.spring_boot_project.domain.usuario.Usuario;
import br.com.fiap3esr.spring_boot_project.infra.security.TokenService;

@Service
public class AuthService{
    private final AuthenticationManager authManager;
    private final TokenService tokenService;

    public AuthService(AuthenticationManager authManager, TokenService tokenService) {
        this.authManager = authManager;
        this.tokenService = tokenService;
    }

    public String login(String email, String senha) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(email, senha);
        Authentication auth = authManager.authenticate(usernamePassword);
        var usuario = (Usuario) auth.getPrincipal(); // aqui vem o user autenticado
        return tokenService.gerarToken(usuario);
    }
}



package br.com.fiap3esr.spring_boot_project.domain.usuario;

public record UserResponse(Long id, String nome, String email, Role role, Boolean enabled) {}
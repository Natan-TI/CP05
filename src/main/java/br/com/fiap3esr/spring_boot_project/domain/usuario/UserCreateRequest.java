package br.com.fiap3esr.spring_boot_project.domain.usuario;

public record UserCreateRequest(String nome, String email, String senha, Role role) {}
package br.com.fiap3esr.spring_boot_project.domain.usuario;

public record ChangePasswordRequest(String currentPassword, String newPassword) {}
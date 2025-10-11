package br.com.fiap3esr.spring_boot_project.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank
        String email,

        @NotBlank
        String senha) {
}
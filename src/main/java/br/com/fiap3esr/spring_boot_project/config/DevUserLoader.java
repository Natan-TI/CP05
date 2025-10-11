package br.com.fiap3esr.spring_boot_project.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.com.fiap3esr.spring_boot_project.domain.usuario.Role;
import br.com.fiap3esr.spring_boot_project.domain.usuario.Usuario;
import br.com.fiap3esr.spring_boot_project.domain.usuario.UsuarioRepository;

@Component
@Profile("!prod")
public class DevUserLoader implements CommandLineRunner {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public DevUserLoader(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        String email = "admin@email.com";

        if (repo.existsByEmail(email)) {
            System.out.println("[DevUserLoader] Usuário admin já existe, ignorando criação.");
            return;
        }

        Usuario admin = new Usuario();
        admin.setNome("Administrador");
        admin.setEmail(email);
        admin.setSenha(encoder.encode("123456"));
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);

        repo.save(admin);
        System.out.println("[DevUserLoader] Usuário admin criado com sucesso!");
    }
}

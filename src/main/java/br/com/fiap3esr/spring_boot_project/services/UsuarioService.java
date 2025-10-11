package br.com.fiap3esr.spring_boot_project.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.fiap3esr.spring_boot_project.domain.usuario.Role;
import br.com.fiap3esr.spring_boot_project.domain.usuario.UserCreateRequest;
import br.com.fiap3esr.spring_boot_project.domain.usuario.UserResponse;
import br.com.fiap3esr.spring_boot_project.domain.usuario.Usuario;
import br.com.fiap3esr.spring_boot_project.domain.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public UserResponse create(UserCreateRequest req) {
        if (repo.existsByEmail(req.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }
        Usuario u = new Usuario();
        u.setNome(req.nome());
        u.setEmail(req.email());
        u.setSenha(encoder.encode(req.senha()));
        u.setRole(req.role() != null ? req.role() : Role.USER);
        u.setEnabled(true);
        repo.save(u);
        return new UserResponse(u.getId(), u.getNome(), u.getEmail(), u.getRole(), u.getEnabled());
    }

    public List<UserResponse> listAll() {
        return repo.findAll().stream()
            .map(u -> new UserResponse(u.getId(), u.getNome(), u.getEmail(), u.getRole(), u.getEnabled()))
            .toList();
    }

    public void updateRole(Long id, Role role) {
        if (repo.updateRole(id, role) == 0) throw new EntityNotFoundException("Usuário não encontrado");
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void changeOwnPassword(Long userId, String currentPassword, String newPassword) {
        Usuario u = repo.findById(userId).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        if (!encoder.matches(currentPassword, u.getSenha())) {
            throw new IllegalArgumentException("Senha atual inválida");
        }
        repo.updatePassword(userId, encoder.encode(newPassword));
    }
}

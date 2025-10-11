package br.com.fiap3esr.spring_boot_project.domain.usuario;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);

    @Modifying
    @Query("update Usuario u set u.senha = :senha where u.id = :id")
    int updatePassword(@Param("id") Long id, @Param("senha") String senha);

    @Modifying
    @Query("update Usuario u set u.role = :role where u.id = :id")
    int updateRole(@Param("id") Long id, @Param("role") Role role);
}
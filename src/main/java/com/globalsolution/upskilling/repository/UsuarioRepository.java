package com.globalsolution.upskilling.repository;

import com.globalsolution.upskilling.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para acesso aos dados de Usuario.
 * Fornece métodos para consultas personalizadas além dos métodos básicos do JPA.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca usuário por email.
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Busca usuário por CPF.
     */
    Optional<Usuario> findByCpf(String cpf);

    /**
     * Verifica se existe usuário com o email informado.
     */
    boolean existsByEmail(String email);

    /**
     * Verifica se existe usuário com o CPF informado.
     */
    boolean existsByCpf(String cpf);

    /**
     * Lista usuários por área de interesse.
     */
    List<Usuario> findByAreaInteresseContainingIgnoreCase(String areaInteresse);

    /**
     * Lista usuários por nível de experiência.
     */
    List<Usuario> findByNivelExperiencia(String nivelExperiencia);

    /**
     * Lista apenas usuários ativos.
     */
    List<Usuario> findByAtivoTrue();

    /**
     * Conta total de usuários ativos.
     */
    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.ativo = true")
    long contarUsuariosAtivos();
}

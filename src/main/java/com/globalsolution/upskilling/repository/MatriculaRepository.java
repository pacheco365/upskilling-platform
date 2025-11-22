package com.globalsolution.upskilling.repository;

import com.globalsolution.upskilling.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para acesso aos dados de Matricula.
 */
@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    /**
     * Lista todas as matrículas de um usuário.
     */
    List<Matricula> findByUsuarioId(Long usuarioId);

    /**
     * Lista todas as matrículas de uma trilha.
     */
    List<Matricula> findByTrilhaId(Long trilhaId);

    /**
     * Busca matrícula específica de um usuário em uma trilha.
     */
    Optional<Matricula> findByUsuarioIdAndTrilhaId(Long usuarioId, Long trilhaId);

    /**
     * Lista matrículas por status.
     */
    List<Matricula> findByStatus(String status);

    /**
     * Verifica se usuário já está matriculado na trilha.
     */
    boolean existsByUsuarioIdAndTrilhaId(Long usuarioId, Long trilhaId);

    /**
     * Lista matrículas em andamento de um usuário.
     */
    @Query("SELECT m FROM Matricula m WHERE m.usuario.id = :usuarioId AND m.status = 'EM_ANDAMENTO'")
    List<Matricula> findMatriculasEmAndamentoPorUsuario(@Param("usuarioId") Long usuarioId);

    /**
     * Lista matrículas concluídas de um usuário.
     */
    @Query("SELECT m FROM Matricula m WHERE m.usuario.id = :usuarioId " +
           "AND (m.status = 'CONCLUÍDO' OR m.status = 'CONCLUIDO')")
    List<Matricula> findMatriculasConcluidasPorUsuario(@Param("usuarioId") Long usuarioId);
}

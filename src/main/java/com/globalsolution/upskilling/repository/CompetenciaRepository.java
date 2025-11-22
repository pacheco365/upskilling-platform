package com.globalsolution.upskilling.repository;

import com.globalsolution.upskilling.model.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para acesso aos dados de Competencia.
 */
@Repository
public interface CompetenciaRepository extends JpaRepository<Competencia, Long> {

    /**
     * Busca competência por nome.
     */
    Optional<Competencia> findByNomeIgnoreCase(String nome);

    /**
     * Busca competências por tipo (HARD_SKILL ou SOFT_SKILL).
     */
    List<Competencia> findByTipo(String tipo);

    /**
     * Busca competências por relevância para 2030.
     */
    List<Competencia> findByRelevancia2030(String relevancia);

    /**
     * Busca todas as hard skills.
     */
    default List<Competencia> findHardSkills() {
        return findByTipo("HARD_SKILL");
    }

    /**
     * Busca todas as soft skills.
     */
    default List<Competencia> findSoftSkills() {
        return findByTipo("SOFT_SKILL");
    }
}

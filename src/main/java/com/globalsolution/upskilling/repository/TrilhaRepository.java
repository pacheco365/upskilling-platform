package com.globalsolution.upskilling.repository;

import com.globalsolution.upskilling.model.TrilhaDeAprendizagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository para acesso aos dados de TrilhaDeAprendizagem.
 * Fornece métodos para consultas personalizadas de trilhas.
 */
@Repository
public interface TrilhaRepository extends JpaRepository<TrilhaDeAprendizagem, Long> {

    /**
     * Busca trilhas por categoria.
     */
    List<TrilhaDeAprendizagem> findByCategoriaContainingIgnoreCase(String categoria);

    /**
     * Busca trilhas por nível de dificuldade.
     */
    List<TrilhaDeAprendizagem> findByNivelDificuldade(String nivelDificuldade);

    /**
     * Busca trilhas ativas.
     */
    List<TrilhaDeAprendizagem> findByAtivaTrue();

    /**
     * Busca trilhas por ODS relacionado.
     */
    List<TrilhaDeAprendizagem> findByOdsRelacionadoContainingIgnoreCase(String odsRelacionado);

    /**
     * Busca trilhas com certificado disponível.
     */
    List<TrilhaDeAprendizagem> findByCertificadoDisponivelTrue();

    /**
     * Busca trilhas por título (busca parcial).
     */
    List<TrilhaDeAprendizagem> findByTituloContainingIgnoreCase(String titulo);

    /**
     * Busca trilhas com carga horária menor ou igual ao valor informado.
     */
    List<TrilhaDeAprendizagem> findByCargaHorariaLessThanEqual(Integer cargaHoraria);

    /**
     * Conta total de trilhas ativas.
     */
    @Query("SELECT COUNT(t) FROM TrilhaDeAprendizagem t WHERE t.ativa = true")
    long contarTrilhasAtivas();

    /**
     * Busca trilhas mais populares (com mais matrículas).
     */
    @Query("SELECT t FROM TrilhaDeAprendizagem t LEFT JOIN t.matriculas m " +
           "GROUP BY t ORDER BY COUNT(m) DESC")
    List<TrilhaDeAprendizagem> findTrilhasMaisPopulares();
}

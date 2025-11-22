package com.globalsolution.upskilling.service;

import com.globalsolution.upskilling.dto.TrilhaDTO;
import com.globalsolution.upskilling.exception.TrilhaNaoEncontradaException;
import com.globalsolution.upskilling.model.TrilhaDeAprendizagem;
import com.globalsolution.upskilling.repository.TrilhaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service com regras de negócio para TrilhaDeAprendizagem.
 * Camada intermediária entre Controller e Repository.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TrilhaService {

    private final TrilhaRepository trilhaRepository;

    /**
     * Lista todas as trilhas.
     */
    @Transactional(readOnly = true)
    public List<TrilhaDTO> listarTodas() {
        log.info("Listando todas as trilhas de aprendizagem");
        return trilhaRepository.findAll()
                .stream()
                .map(TrilhaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca trilha por ID.
     */
    @Transactional(readOnly = true)
    public TrilhaDTO buscarPorId(Long id) {
        log.info("Buscando trilha com ID: {}", id);
        TrilhaDeAprendizagem trilha = trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));
        return TrilhaDTO.fromEntity(trilha);
    }

    /**
     * Cria nova trilha.
     */
    @Transactional
    public TrilhaDTO criar(TrilhaDTO dto) {
        log.info("Criando nova trilha: {}", dto.getTitulo());

        TrilhaDeAprendizagem trilha = dto.toEntity();
        TrilhaDeAprendizagem salva = trilhaRepository.save(trilha);
        log.info("Trilha criada com sucesso. ID: {}", salva.getId());
        return TrilhaDTO.fromEntity(salva);
    }

    /**
     * Atualiza trilha existente.
     */
    @Transactional
    public TrilhaDTO atualizar(Long id, TrilhaDTO dto) {
        log.info("Atualizando trilha com ID: {}", id);

        TrilhaDeAprendizagem trilha = trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));

        // Atualizar campos
        trilha.setTitulo(dto.getTitulo());
        trilha.setDescricao(dto.getDescricao());
        trilha.setCategoria(dto.getCategoria());
        trilha.setNivelDificuldade(dto.getNivelDificuldade());
        trilha.setCargaHoraria(dto.getCargaHoraria());
        trilha.setOdsRelacionado(dto.getOdsRelacionado());
        if (dto.getCertificadoDisponivel() != null) {
            trilha.setCertificadoDisponivel(dto.getCertificadoDisponivel());
        }
        if (dto.getAtiva() != null) {
            trilha.setAtiva(dto.getAtiva());
        }

        TrilhaDeAprendizagem atualizada = trilhaRepository.save(trilha);
        log.info("Trilha atualizada com sucesso. ID: {}", id);
        return TrilhaDTO.fromEntity(atualizada);
    }

    /**
     * Remove trilha por ID.
     */
    @Transactional
    public void deletar(Long id) {
        log.info("Deletando trilha com ID: {}", id);

        if (!trilhaRepository.existsById(id)) {
            throw new TrilhaNaoEncontradaException(id);
        }

        trilhaRepository.deleteById(id);
        log.info("Trilha deletada com sucesso. ID: {}", id);
    }

    /**
     * Lista trilhas ativas.
     */
    @Transactional(readOnly = true)
    public List<TrilhaDTO> listarAtivas() {
        log.info("Listando trilhas ativas");
        return trilhaRepository.findByAtivaTrue()
                .stream()
                .map(TrilhaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca trilhas por categoria.
     */
    @Transactional(readOnly = true)
    public List<TrilhaDTO> buscarPorCategoria(String categoria) {
        log.info("Buscando trilhas por categoria: {}", categoria);
        return trilhaRepository.findByCategoriaContainingIgnoreCase(categoria)
                .stream()
                .map(TrilhaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca trilhas por nível de dificuldade.
     */
    @Transactional(readOnly = true)
    public List<TrilhaDTO> buscarPorNivel(String nivel) {
        log.info("Buscando trilhas por nível: {}", nivel);
        return trilhaRepository.findByNivelDificuldade(nivel)
                .stream()
                .map(TrilhaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Lista trilhas mais populares.
     */
    @Transactional(readOnly = true)
    public List<TrilhaDTO> listarMaisPopulares() {
        log.info("Listando trilhas mais populares");
        return trilhaRepository.findTrilhasMaisPopulares()
                .stream()
                .map(TrilhaDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

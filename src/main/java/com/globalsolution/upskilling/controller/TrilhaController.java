package com.globalsolution.upskilling.controller;

import com.globalsolution.upskilling.dto.TrilhaDTO;
import com.globalsolution.upskilling.service.TrilhaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para gerenciamento de Trilhas de Aprendizagem.
 * Endpoints para CRUD completo de trilhas focadas no futuro do trabalho.
 *
 * Base URL: /api/trilhas
 */
@RestController
@RequestMapping("/api/trilhas")
@RequiredArgsConstructor
public class TrilhaController {

    private final TrilhaService trilhaService;

    /**
     * GET /api/trilhas
     * Lista todas as trilhas de aprendizagem.
     */
    @GetMapping
    public ResponseEntity<List<TrilhaDTO>> listarTodas() {
        List<TrilhaDTO> trilhas = trilhaService.listarTodas();
        return ResponseEntity.ok(trilhas);
    }

    /**
     * GET /api/trilhas/{id}
     * Busca trilha por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TrilhaDTO> buscarPorId(@PathVariable Long id) {
        TrilhaDTO trilha = trilhaService.buscarPorId(id);
        return ResponseEntity.ok(trilha);
    }

    /**
     * POST /api/trilhas
     * Cria nova trilha.
     */
    @PostMapping
    public ResponseEntity<TrilhaDTO> criar(@Valid @RequestBody TrilhaDTO dto) {
        TrilhaDTO criada = trilhaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    /**
     * PUT /api/trilhas/{id}
     * Atualiza trilha existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TrilhaDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TrilhaDTO dto) {
        TrilhaDTO atualizada = trilhaService.atualizar(id, dto);
        return ResponseEntity.ok(atualizada);
    }

    /**
     * DELETE /api/trilhas/{id}
     * Remove trilha por ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        trilhaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /api/trilhas/ativas
     * Lista apenas trilhas ativas.
     */
    @GetMapping("/ativas")
    public ResponseEntity<List<TrilhaDTO>> listarAtivas() {
        List<TrilhaDTO> trilhas = trilhaService.listarAtivas();
        return ResponseEntity.ok(trilhas);
    }

    /**
     * GET /api/trilhas/categoria/{categoria}
     * Busca trilhas por categoria.
     */
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<TrilhaDTO>> buscarPorCategoria(@PathVariable String categoria) {
        List<TrilhaDTO> trilhas = trilhaService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(trilhas);
    }

    /**
     * GET /api/trilhas/nivel/{nivel}
     * Busca trilhas por nível de dificuldade.
     */
    @GetMapping("/nivel/{nivel}")
    public ResponseEntity<List<TrilhaDTO>> buscarPorNivel(@PathVariable String nivel) {
        List<TrilhaDTO> trilhas = trilhaService.buscarPorNivel(nivel);
        return ResponseEntity.ok(trilhas);
    }

    /**
     * GET /api/trilhas/populares
     * Lista trilhas mais populares (com mais matrículas).
     */
    @GetMapping("/populares")
    public ResponseEntity<List<TrilhaDTO>> listarMaisPopulares() {
        List<TrilhaDTO> trilhas = trilhaService.listarMaisPopulares();
        return ResponseEntity.ok(trilhas);
    }
}

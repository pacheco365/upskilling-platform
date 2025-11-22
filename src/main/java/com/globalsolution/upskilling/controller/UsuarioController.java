package com.globalsolution.upskilling.controller;

import com.globalsolution.upskilling.dto.UsuarioDTO;
import com.globalsolution.upskilling.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para gerenciamento de Usuários.
 * Endpoints para CRUD completo de usuários da plataforma de upskilling.
 *
 * Base URL: /api/usuarios
 */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * GET /api/usuarios
     * Lista todos os usuários cadastrados.
     */
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarTodos() {
        List<UsuarioDTO> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * GET /api/usuarios/{id}
     * Busca usuário por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscarPorId(@PathVariable Long id) {
        UsuarioDTO usuario = usuarioService.buscarPorId(id);
        return ResponseEntity.ok(usuario);
    }

    /**
     * POST /api/usuarios
     * Cria novo usuário.
     */
    @PostMapping
    public ResponseEntity<UsuarioDTO> criar(@Valid @RequestBody UsuarioDTO dto) {
        UsuarioDTO criado = usuarioService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * PUT /api/usuarios/{id}
     * Atualiza usuário existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioDTO dto) {
        UsuarioDTO atualizado = usuarioService.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    /**
     * DELETE /api/usuarios/{id}
     * Remove usuário por ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /api/usuarios/ativos
     * Lista apenas usuários ativos.
     */
    @GetMapping("/ativos")
    public ResponseEntity<List<UsuarioDTO>> listarAtivos() {
        List<UsuarioDTO> usuarios = usuarioService.listarAtivos();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * GET /api/usuarios/area/{areaInteresse}
     * Busca usuários por área de interesse.
     */
    @GetMapping("/area/{areaInteresse}")
    public ResponseEntity<List<UsuarioDTO>> buscarPorAreaInteresse(
            @PathVariable String areaInteresse) {
        List<UsuarioDTO> usuarios = usuarioService.buscarPorAreaInteresse(areaInteresse);
        return ResponseEntity.ok(usuarios);
    }
}

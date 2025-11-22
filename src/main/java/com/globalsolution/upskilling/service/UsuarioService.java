package com.globalsolution.upskilling.service;

import com.globalsolution.upskilling.dto.UsuarioDTO;
import com.globalsolution.upskilling.exception.RecursoJaExisteException;
import com.globalsolution.upskilling.exception.UsuarioNaoEncontradoException;
import com.globalsolution.upskilling.model.Usuario;
import com.globalsolution.upskilling.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service com regras de negócio para Usuario.
 * Camada intermediária entre Controller e Repository.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Lista todos os usuários.
     */
    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarTodos() {
        log.info("Listando todos os usuários");
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca usuário por ID.
     */
    @Transactional(readOnly = true)
    public UsuarioDTO buscarPorId(Long id) {
        log.info("Buscando usuário com ID: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
        return UsuarioDTO.fromEntity(usuario);
    }

    /**
     * Cria novo usuário.
     */
    @Transactional
    public UsuarioDTO criar(UsuarioDTO dto) {
        log.info("Criando novo usuário: {}", dto.getEmail());

        // Validar se email já existe
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RecursoJaExisteException("Já existe um usuário com o email: " + dto.getEmail());
        }

        // Validar se CPF já existe
        if (usuarioRepository.existsByCpf(dto.getCpf())) {
            throw new RecursoJaExisteException("Já existe um usuário com o CPF: " + dto.getCpf());
        }

        Usuario usuario = dto.toEntity();
        Usuario salvo = usuarioRepository.save(usuario);
        log.info("Usuário criado com sucesso. ID: {}", salvo.getId());
        return UsuarioDTO.fromEntity(salvo);
    }

    /**
     * Atualiza usuário existente.
     */
    @Transactional
    public UsuarioDTO atualizar(Long id, UsuarioDTO dto) {
        log.info("Atualizando usuário com ID: {}", id);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        // Validar email se foi alterado
        if (!usuario.getEmail().equals(dto.getEmail()) &&
            usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RecursoJaExisteException("Já existe um usuário com o email: " + dto.getEmail());
        }

        // Validar CPF se foi alterado
        if (!usuario.getCpf().equals(dto.getCpf()) &&
            usuarioRepository.existsByCpf(dto.getCpf())) {
            throw new RecursoJaExisteException("Já existe um usuário com o CPF: " + dto.getCpf());
        }

        // Atualizar campos
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setCpf(dto.getCpf());
        usuario.setTelefone(dto.getTelefone());
        usuario.setAreaInteresse(dto.getAreaInteresse());
        usuario.setNivelExperiencia(dto.getNivelExperiencia());
        usuario.setObjetivoAprendizagem(dto.getObjetivoAprendizagem());
        if (dto.getAtivo() != null) {
            usuario.setAtivo(dto.getAtivo());
        }

        Usuario atualizado = usuarioRepository.save(usuario);
        log.info("Usuário atualizado com sucesso. ID: {}", id);
        return UsuarioDTO.fromEntity(atualizado);
    }

    /**
     * Remove usuário por ID.
     */
    @Transactional
    public void deletar(Long id) {
        log.info("Deletando usuário com ID: {}", id);

        if (!usuarioRepository.existsById(id)) {
            throw new UsuarioNaoEncontradoException(id);
        }

        usuarioRepository.deleteById(id);
        log.info("Usuário deletado com sucesso. ID: {}", id);
    }

    /**
     * Lista usuários ativos.
     */
    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarAtivos() {
        log.info("Listando usuários ativos");
        return usuarioRepository.findByAtivoTrue()
                .stream()
                .map(UsuarioDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca usuários por área de interesse.
     */
    @Transactional(readOnly = true)
    public List<UsuarioDTO> buscarPorAreaInteresse(String areaInteresse) {
        log.info("Buscando usuários por área de interesse: {}", areaInteresse);
        return usuarioRepository.findByAreaInteresseContainingIgnoreCase(areaInteresse)
                .stream()
                .map(UsuarioDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

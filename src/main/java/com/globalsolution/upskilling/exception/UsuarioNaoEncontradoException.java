package com.globalsolution.upskilling.exception;

/**
 * Exceção lançada quando um usuário não é encontrado no sistema.
 */
public class UsuarioNaoEncontradoException extends RuntimeException {

    public UsuarioNaoEncontradoException(Long id) {
        super("Usuário não encontrado com ID: " + id);
    }

    public UsuarioNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

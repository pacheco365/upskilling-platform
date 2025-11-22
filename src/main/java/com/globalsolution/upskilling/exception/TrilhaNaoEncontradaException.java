package com.globalsolution.upskilling.exception;

/**
 * Exceção lançada quando uma trilha de aprendizagem não é encontrada no sistema.
 */
public class TrilhaNaoEncontradaException extends RuntimeException {

    public TrilhaNaoEncontradaException(Long id) {
        super("Trilha de aprendizagem não encontrada com ID: " + id);
    }

    public TrilhaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}

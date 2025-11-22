package com.globalsolution.upskilling.exception;

/**
 * Exceção lançada quando tenta-se criar um recurso que já existe
 * (ex: email ou CPF duplicado).
 */
public class RecursoJaExisteException extends RuntimeException {

    public RecursoJaExisteException(String mensagem) {
        super(mensagem);
    }
}

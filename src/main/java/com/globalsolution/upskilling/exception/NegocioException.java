package com.globalsolution.upskilling.exception;

/**
 * Exceção genérica para regras de negócio.
 */
public class NegocioException extends RuntimeException {

    public NegocioException(String mensagem) {
        super(mensagem);
    }
}

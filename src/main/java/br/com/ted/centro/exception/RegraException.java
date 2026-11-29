package br.com.ted.centro.exception;

/** Regra de negócio violada (vira HTTP 400), igual ao TED 1. */
public class RegraException extends RuntimeException {

    public RegraException(String mensagem) {
        super(mensagem);
    }
}

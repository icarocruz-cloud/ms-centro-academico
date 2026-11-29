package br.com.ted.centro.exception;

/** Registro não encontrado (vira HTTP 404), igual ao TED 1. */
public class NaoEncontradoException extends RuntimeException {

    public NaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

package br.com.ted.centro.dto;

/**
 * Formato de erro igual ao do TED 1: {"mensagem": "..."}.
 * O front lê esse campo para mostrar o erro na tela.
 */
public record ErroResponse(String mensagem) {
}

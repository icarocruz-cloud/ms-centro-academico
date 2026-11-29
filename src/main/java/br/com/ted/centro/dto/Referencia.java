package br.com.ted.centro.dto;

/**
 * Referência a um registro de outro microserviço, no formato que o front do TED 1 envia:
 * "ies": {"id": 1}. Os outros campos que vierem junto (sigla, nome...) são ignorados.
 */
public record Referencia(Long id) {
}

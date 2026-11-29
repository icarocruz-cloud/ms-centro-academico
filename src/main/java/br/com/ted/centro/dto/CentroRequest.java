package br.com.ted.centro.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * O que o front envia no cadastro (POST) e na edição (PUT) do centro.
 *
 * Compatível com o front do TED 1, que manda "ies": {"id": 1}, "coordenador": {"id": 2}
 * e também "coordenadorId". Aceitamos os dois formatos; o objeto aninhado tem prioridade
 * (é ele que o select da tela altera).
 */
public record CentroRequest(
        @NotBlank(message = "Informe a sigla")
        String sigla,
        @NotBlank(message = "Informe o nome")
        String nome,
        @NotBlank(message = "Informe o e-mail")
        @Email(message = "E-mail inválido")
        String email,
        @NotBlank(message = "Informe o telefone")
        String telefone,
        Long iesId,
        Referencia ies,
        Long coordenadorId,
        Referencia coordenador) {

    public Long iesIdInformado() {
        return ies != null && ies.id() != null ? ies.id() : iesId;
    }

    public Long coordenadorIdInformado() {
        return coordenador != null && coordenador.id() != null ? coordenador.id() : coordenadorId;
    }
}

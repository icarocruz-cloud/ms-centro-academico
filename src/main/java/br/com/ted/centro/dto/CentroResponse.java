package br.com.ted.centro.dto;

import br.com.ted.centro.model.CentroAcademico;
import br.com.ted.centro.model.Status;

import java.time.LocalDateTime;

/**
 * O que a API devolve sobre um centro. Devolve iesId e coordenadorId;
 * a sigla da IES e o nome do coordenador são juntados pela Gateway (composição).
 */
public record CentroResponse(
        Long id,
        String sigla,
        String nome,
        String email,
        String telefone,
        Long iesId,
        Long coordenadorId,
        LocalDateTime dataCadastro,
        Status status) {

    public static CentroResponse de(CentroAcademico c) {
        return new CentroResponse(c.getId(), c.getSigla(), c.getNome(), c.getEmail(), c.getTelefone(),
                c.getIesId(), c.getCoordenadorId(), c.getDataCadastro(), c.getStatus());
    }
}

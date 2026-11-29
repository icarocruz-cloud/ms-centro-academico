package br.com.ted.centro.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Centro acadêmico (escola) de uma IES.
 *
 * No TED 1 tinha @ManyToOne Ies e @ManyToOne Docente. A IES agora é do ms-ies e o
 * docente é do ms-docente, então aqui guardamos só os IDs (baixo acoplamento:
 * entidades de microserviços diferentes nunca se relacionam por JPA).
 */
@Entity
@Getter
@Setter
public class CentroAcademico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sigla;
    private String nome;
    private String email;
    private String telefone;

    /** ID da IES no ms-ies. */
    private Long iesId;

    /** ID do docente coordenador no ms-docente (pode ser nulo). */
    private Long coordenadorId;

    private LocalDateTime dataCadastro;

    @Enumerated(EnumType.STRING)
    private Status status;
}

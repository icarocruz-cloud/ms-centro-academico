package br.com.ted.centro.config;

import br.com.ted.centro.model.CentroAcademico;
import br.com.ted.centro.model.Status;
import br.com.ted.centro.repository.CentroAcademicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Carga inicial igual ao TED 1: centro id 1 = CCET, da IES 1 (UCSAL),
 * coordenado pelo docente 1 (Maria Coordenadora, no ms-docente).
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CentroAcademicoRepository repository;

    @Override
    public void run(String... args) {
        if (repository.existsBySigla("CCET")) {
            return;
        }
        CentroAcademico ccet = new CentroAcademico();
        ccet.setSigla("CCET");
        ccet.setNome("Escola de Engenharias e Ciências Tecnológicas");
        ccet.setEmail("ccet@ucsal.br");
        ccet.setTelefone("(71) 3203-8801");
        ccet.setIesId(1L);
        ccet.setCoordenadorId(1L);
        ccet.setDataCadastro(LocalDateTime.now());
        ccet.setStatus(Status.ATIVO);
        repository.save(ccet);
    }
}

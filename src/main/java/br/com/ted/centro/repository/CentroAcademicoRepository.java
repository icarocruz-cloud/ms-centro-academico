package br.com.ted.centro.repository;

import br.com.ted.centro.model.CentroAcademico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CentroAcademicoRepository extends JpaRepository<CentroAcademico, Long> {

    /** Usado pela Gateway para bloquear a exclusão de uma IES que tem centros. */
    List<CentroAcademico> findByIesId(Long iesId);

    /** "Este docente já coordena outro centro acadêmico" (igual ao TED 1). */
    boolean existsByCoordenadorIdAndIdNot(Long coordenadorId, Long id);

    boolean existsBySigla(String sigla);
}

package br.com.ted.centro.service;

import br.com.ted.centro.dto.CentroRequest;
import br.com.ted.centro.dto.CentroResponse;
import br.com.ted.centro.exception.NaoEncontradoException;
import br.com.ted.centro.exception.RegraException;
import br.com.ted.centro.model.CentroAcademico;
import br.com.ted.centro.model.Status;
import br.com.ted.centro.repository.CentroAcademicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Regras do centro acadêmico (vieram do CentroAcademicoService do TED 1).
 *
 * FICA aqui (só usa dados deste serviço):
 * - "Este docente já coordena outro centro acadêmico".
 *
 * FOI para a API Gateway (depende de outros serviços; este serviço NUNCA chama outro):
 * - "A IES está inativa" (consulta o ms-ies);
 * - "O coordenador precisa ser um docente deste centro acadêmico" (consulta o ms-docente);
 * - exclusão bloqueada se houver cursos, docentes ou espaços (consulta ms-curso, ms-docente e ms-espaco).
 * A auditoria também saiu daqui: é a Gateway que grava o log.
 */
@Service
@RequiredArgsConstructor
public class CentroAcademicoService {

    private final CentroAcademicoRepository repository;

    public List<CentroResponse> listar() {
        return repository.findAll().stream().map(CentroResponse::de).toList();
    }

    public List<CentroResponse> listarPorIes(Long iesId) {
        return repository.findByIesId(iesId).stream().map(CentroResponse::de).toList();
    }

    public CentroResponse buscar(Long id) {
        return CentroResponse.de(buscarEntidade(id));
    }

    /** Cadastro: nasce ATIVO, sem coordenador (igual ao TED 1: o coordenador é escolhido na edição). */
    @Transactional
    public CentroResponse salvar(CentroRequest dados) {
        CentroAcademico centro = new CentroAcademico();
        copiar(dados, centro);
        centro.setCoordenadorId(null);
        centro.setDataCadastro(LocalDateTime.now());
        centro.setStatus(Status.ATIVO);
        return CentroResponse.de(repository.save(centro));
    }

    /** Edição: aqui se escolhe o coordenador. Mantém data de cadastro e status. */
    @Transactional
    public CentroResponse atualizar(Long id, CentroRequest dados) {
        CentroAcademico centro = buscarEntidade(id);
        Long coordenadorId = dados.coordenadorIdInformado();
        if (coordenadorId != null && repository.existsByCoordenadorIdAndIdNot(coordenadorId, id)) {
            throw new RegraException("Este docente já coordena outro centro acadêmico");
        }
        copiar(dados, centro);
        centro.setCoordenadorId(coordenadorId);
        return CentroResponse.de(repository.save(centro));
    }

    @Transactional
    public CentroResponse alterarStatus(Long id, Status status) {
        CentroAcademico centro = buscarEntidade(id);
        centro.setStatus(status);
        return CentroResponse.de(repository.save(centro));
    }

    /** Só exclui. A checagem de cursos/docentes/espaços é feita pela Gateway antes. */
    @Transactional
    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private CentroAcademico buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Centro acadêmico não encontrado"));
    }

    private void copiar(CentroRequest dados, CentroAcademico centro) {
        if (dados.iesIdInformado() == null) {
            throw new RegraException("Informe a IES");
        }
        centro.setSigla(dados.sigla());
        centro.setNome(dados.nome());
        centro.setEmail(dados.email());
        centro.setTelefone(dados.telefone());
        centro.setIesId(dados.iesIdInformado());
    }
}

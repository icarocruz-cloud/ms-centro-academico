package br.com.ted.centro.controller;

import br.com.ted.centro.dto.CentroRequest;
import br.com.ted.centro.dto.CentroResponse;
import br.com.ted.centro.model.Status;
import br.com.ted.centro.service.CentroAcademicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints do centro acadêmico usados pelo front (mesmas URLs do TED 1).
 * A Gateway só deixa chegar aqui quem tem o perfil ADMINISTRADOR.
 */
@RestController
@RequestMapping("/api/admin/centros")
@RequiredArgsConstructor
public class CentroAcademicoController {

    private final CentroAcademicoService service;

    @GetMapping
    public List<CentroResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CentroResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public CentroResponse salvar(@Valid @RequestBody CentroRequest dados) {
        return service.salvar(dados);
    }

    @PutMapping("/{id}")
    public CentroResponse atualizar(@PathVariable Long id, @Valid @RequestBody CentroRequest dados) {
        return service.atualizar(id, dados);
    }

    @PatchMapping("/{id}/inativar")
    public CentroResponse inativar(@PathVariable Long id) {
        return service.alterarStatus(id, Status.INATIVO);
    }

    @PatchMapping("/{id}/reativar")
    public CentroResponse reativar(@PathVariable Long id) {
        return service.alterarStatus(id, Status.ATIVO);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}

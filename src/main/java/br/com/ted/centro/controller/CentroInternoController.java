package br.com.ted.centro.controller;

import br.com.ted.centro.dto.CentroResponse;
import br.com.ted.centro.service.CentroAcademicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints chamados só pela API Gateway (orquestrador), nunca pelo front.
 * Ficam fora de /api/ para a Gateway não expor essas rotas ao público.
 */
@RestController
@RequestMapping("/interno/centros")
@RequiredArgsConstructor
public class CentroInternoController {

    private final CentroAcademicoService service;

    /** Dados do centro (a Gateway usa no relatório do colaborador, por exemplo). */
    @GetMapping("/{id}")
    public CentroResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    /** Centros de uma IES ([] se nenhum): a Gateway usa para bloquear a exclusão da IES. */
    @GetMapping
    public List<CentroResponse> listarPorIes(@RequestParam Long iesId) {
        return service.listarPorIes(iesId);
    }
}

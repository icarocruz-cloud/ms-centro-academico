package br.com.ted.centro.exception;

import br.com.ted.centro.dto.ErroResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Transforma as exceções em respostas HTTP no formato do TED 1: {"mensagem": "..."}.
 * 400 = regra de negócio / validação / duplicidade ; 404 = não encontrado.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraException.class)
    public ResponseEntity<ErroResponse> regra(RegraException e) {
        return ResponseEntity.badRequest().body(new ErroResponse(e.getMessage()));
    }

    @ExceptionHandler(NaoEncontradoException.class)
    public ResponseEntity<ErroResponse> naoEncontrado(NaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroResponse(e.getMessage()));
    }

    /** Erros do @Valid: devolve a primeira mensagem, como no TED 1. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> validacao(MethodArgumentNotValidException e) {
        String mensagem = e.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(new ErroResponse(mensagem));
    }

    /** Sigla/matrícula repetida (restrição unique do banco), igual ao TED 1. */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResponse> duplicado(DataIntegrityViolationException e) {
        return ResponseEntity.badRequest().body(new ErroResponse("Já existe um registro com esses dados."));
    }

    /** JSON malformado ou valor que não existe no enum. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> jsonInvalido(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest().body(new ErroResponse("Dados inválidos na requisição"));
    }
}

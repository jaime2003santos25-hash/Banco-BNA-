package br.com.escola.bancaria.exception;

import br.com.escola.bancaria.dto.ErroResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> tratarNaoEncontrado(
            RecursoNaoEncontradoException ex,
            HttpServletRequest request) {

        return criarResposta(
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request
        );
    }

    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<ErroResponse> tratarConflito(
            ConflitoException ex,
            HttpServletRequest request) {

        return criarResposta(
            HttpStatus.CONFLICT,
            ex.getMessage(),
            request
        );
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResponse> tratarRegraNegocio(
            RegraNegocioException ex,
            HttpServletRequest request) {

        return criarResposta(
            HttpStatus.BAD_REQUEST,
            ex.getMessage(),
            request
        );
    }

    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        ConstraintViolationException.class,
        HttpMessageNotReadableException.class
    })
    public ResponseEntity<ErroResponse> tratarDadosInvalidos(
            Exception ex,
            HttpServletRequest request) {

        String mensagem = "Os dados enviados são inválidos.";

        if (ex instanceof MethodArgumentNotValidException erro) {
            mensagem = erro.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(campo -> campo.getDefaultMessage())
                .orElse(mensagem);
        }

        return criarResposta(
            HttpStatus.BAD_REQUEST,
            mensagem,
            request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> tratarErroInterno(
            Exception ex,
            HttpServletRequest request) {

        return criarResposta(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Ocorreu um erro interno no servidor.",
            request
        );
    }

    private ResponseEntity<ErroResponse> criarResposta(
            HttpStatus status,
            String mensagem,
            HttpServletRequest request) {

        ErroResponse erro = new ErroResponse(
            status.value(),
            status.getReasonPhrase(),
            mensagem,
            request.getRequestURI()
        );

        return ResponseEntity.status(status).body(erro);
    }
}
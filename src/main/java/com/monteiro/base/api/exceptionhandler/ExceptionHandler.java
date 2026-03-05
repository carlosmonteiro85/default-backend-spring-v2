package com.monteiro.base.api.exceptionhandler;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.monteiro.base.domain.enuns.ProblemType;
import com.monteiro.base.domain.exception.NegocioException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


import org.springframework.http.HttpStatusCode;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ExceptionHandler extends ResponseEntityExceptionHandler {

    public static final String MSG_ERRO_GENETICA = "Ocorreu um erro interno inesperado no sistema. Tente novamente e se"
            + " o problema persistir, entre em contato com o administrador do sistema";

    @Value("${problemType.url}")
    private String url;

    @org.springframework.web.bind.annotation.ExceptionHandler(NegocioException.class)
    public ResponseEntity<Object> handleNegocioException(NegocioException ex, WebRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String detalhe = ex.getMessage();

        Problema problem = Problema.criarProblemaBuilder(status, ProblemType.ERRO_NEGOCIO, detalhe, url,
                detalhe);
        return handleExceptionInternal(ex, problem, new HttpHeaders(), status, request);
    }

    @Override
    @SuppressWarnings("java:S2638")
    protected ResponseEntity<Object> handleExceptionInternal(
            @NonNull Exception ex,
            Object body,
            @NonNull HttpHeaders headers,
            @NonNull HttpStatusCode status,
            @NonNull WebRequest request) {

        if (Objects.isNull(body)) {
            body = Problema.builder()
                    .status(status.value())
                    .titulo(status.toString())
                    .menssagemUsuario(MSG_ERRO_GENETICA)
                    .data(LocalDate.now())
                    .build();
        } else if (body instanceof String string) {
            body = Problema.builder()
                    .data(LocalDate.now())
                    .titulo(string)
                    .status(status.value())
                    .menssagemUsuario(MSG_ERRO_GENETICA)
                    .build();
        }

        return super.handleExceptionInternal(ex, body, headers, status, request);
    }

    @Builder
    @Getter
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Problema{

        private Integer status;
        private String tipo;
        private String titulo;
        private String detalhe;
        private String menssagemUsuario;

        @JsonFormat(pattern = "dd/MM/yyyy")
        private LocalDate data;

        private List<Objecto> objects;

        public static Problema criarProblemaBuilder(
                HttpStatus status,
                ProblemType tipoProblema,
                String detalhe,
                String url,
                String menssagemUsuario) {
            return Problema.builder()
                    .status(status.value())
                    .tipo(url)
                    .titulo(tipoProblema.getTitle())
                    .detalhe(detalhe)
                    .menssagemUsuario(menssagemUsuario)
                    .data(LocalDate.now())
                    .build();
        }

    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Objecto {
        private String nome;
        private String menssagemUsuario;
    }
}

package br.com.fiap.auraquest.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.sql.SQLIntegrityConstraintViolationException; // 1. IMPORTAR A EXCEÇÃO SQL
import java.util.List;
import java.util.stream.Collectors;


@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {

        if (exception instanceof ConstraintViolationException) {
            return handleConstraintViolation((ConstraintViolationException) exception);
        }

        if (exception instanceof EntidadeNaoEncontradaException) {
            return handleEntidadeNaoEncontrada((EntidadeNaoEncontradaException) exception);
        }

        Throwable cause = exception.getCause();
        if (cause instanceof SQLIntegrityConstraintViolationException) {
            return handleSqlIntegrityException((SQLIntegrityConstraintViolationException) cause);
        }

        return handleGenericException(exception);
    }

    // Retorna 400 Bad Request
    private Response handleConstraintViolation(ConstraintViolationException e) {
        List<String> erros = e.getConstraintViolations()
                .stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.toList());

        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.BAD_REQUEST.getStatusCode(),
                "Erro de validação",
                erros
        );
        return Response.status(Response.Status.BAD_REQUEST).entity(errorResponse).build();
    }

    private Response handleEntidadeNaoEncontrada(EntidadeNaoEncontradaException e) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.NOT_FOUND.getStatusCode(),
                "Recurso não encontrado",
                List.of(e.getMessage())
        );
        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
    }

    private Response handleSqlIntegrityException(SQLIntegrityConstraintViolationException e) {
        String mensagem;

        if (e.getErrorCode() == 1) {
            mensagem = "E-mail já cadastrado. Por favor, utilize outro e-mail ou faça login.";
        } else {
            mensagem = "Erro de integridade dos dados: " + e.getMessage();
        }

        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.CONFLICT.getStatusCode(), // 409
                "Conflito de dados",
                List.of(mensagem)
        );
        return Response.status(Response.Status.CONFLICT).entity(errorResponse).build();
    }

    private Response handleGenericException(Exception e) {
        e.printStackTrace(); // Para debug

        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(),
                "Erro interno do servidor",
                List.of("Ocorreu um erro inesperado. Contate o administrador.")
        );
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorResponse).build();
    }


    public static class ErrorResponse {
        private int status;
        private String titulo;
        private List<String> mensagens;

        public ErrorResponse(int status, String titulo, List<String> mensagens) {
            this.status = status;
            this.titulo = titulo;
            this.mensagens = mensagens;
        }

        public int getStatus() { return status; }
        public String getTitulo() { return titulo; }
        public List<String> getMensagens() { return mensagens; }
    }
}
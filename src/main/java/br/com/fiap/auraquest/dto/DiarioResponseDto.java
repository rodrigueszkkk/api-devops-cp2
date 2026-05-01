package br.com.fiap.auraquest.dto;

import java.time.LocalDate;

public class DiarioResponseDto {

    private long id;
    private LocalDate dataLog;
    private int sentimento;
    private String feedback;
    private UsuarioResponseDto usuario;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDataLog() {
        return dataLog;
    }

    public void setDataLog(LocalDate dataLog) {
        this.dataLog = dataLog;
    }

    public int getSentimento() {
        return sentimento;
    }

    public void setSentimento(int sentimento) {
        this.sentimento = sentimento;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public UsuarioResponseDto getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDto usuario) {
        this.usuario = usuario;
    }
}
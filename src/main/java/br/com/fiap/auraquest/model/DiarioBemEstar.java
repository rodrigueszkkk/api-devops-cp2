package br.com.fiap.auraquest.model;

import java.time.LocalDate;

public class DiarioBemEstar {

    private long id;
    private Usuario usuario; // Usuário que fez o log
    private LocalDate dataLog; // Data do registro
    private int sentimento; // 1 a 4
    private String feedback; // Opcional

    public DiarioBemEstar() {
    }

    public DiarioBemEstar(long id, Usuario usuario, LocalDate dataLog, int sentimento, String feedback) {
        this.id = id;
        this.usuario = usuario;
        this.dataLog = dataLog;
        this.sentimento = sentimento;
        this.feedback = feedback;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
}
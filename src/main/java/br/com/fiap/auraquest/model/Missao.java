package br.com.fiap.auraquest.model;

import java.time.LocalDate;

public class Missao {

    private long id;
    private Usuario usuario; // O usuário que iniciou
    private Trilha trilha;   // A trilha que foi iniciada
    private int progresso;   // Ex: 78 (para 78%)
    private String status;   // Ex: "EM_PROGRESSO"
    private LocalDate dataInicio;
    private LocalDate dataConclusao; // Pode ser nulo


    public Missao() {
    }

    public Missao(long id, Usuario usuario, Trilha trilha, int progresso, String status, LocalDate dataInicio, LocalDate dataConclusao) {
        this.id = id;
        this.usuario = usuario;
        this.trilha = trilha;
        this.progresso = progresso;
        this.status = status;
        this.dataInicio = dataInicio;
        this.dataConclusao = dataConclusao;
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

    public Trilha getTrilha() {
        return trilha;
    }

    public void setTrilha(Trilha trilha) {
        this.trilha = trilha;
    }

    public int getProgresso() {
        return progresso;
    }

    public void setProgresso(int progresso) {
        this.progresso = progresso;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
package br.com.fiap.auraquest.dto;

import java.time.LocalDate;

public class MissaoResponseDto {

    private long id;
    private int progresso;
    private String status;
    private LocalDate dataInicio;
    private UsuarioResponseDto usuario;
    private TrilhaResponseDto trilha;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public UsuarioResponseDto getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDto usuario) {
        this.usuario = usuario;
    }

    public TrilhaResponseDto getTrilha() {
        return trilha;
    }

    public void setTrilha(TrilhaResponseDto trilha) {
        this.trilha = trilha;
    }
}
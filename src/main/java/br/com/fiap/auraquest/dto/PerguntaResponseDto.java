package br.com.fiap.auraquest.dto;

import java.util.List;

public class PerguntaResponseDto {
    private long id;
    private String texto;
    private String tipoSelecao;
    private List<OpcaoResponseDto> opcoes; // Lista de DTOs de Opção

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getTipoSelecao() {
        return tipoSelecao;
    }

    public void setTipoSelecao(String tipoSelecao) {
        this.tipoSelecao = tipoSelecao;
    }

    public List<OpcaoResponseDto> getOpcoes() {
        return opcoes;
    }

    public void setOpcoes(List<OpcaoResponseDto> opcoes) {
        this.opcoes = opcoes;
    }
}
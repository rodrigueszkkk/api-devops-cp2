package br.com.fiap.auraquest.model;

import java.util.List;

public class Pergunta {
    private long id;
    private String texto;
    private String tipoSelecao; // "SINGLE" ou "MULTIPLE"
    private List<Opcao> opcoes; // Lista de opções aninhadas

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

    public List<Opcao> getOpcoes() {
        return opcoes;
    }

    public void setOpcoes(List<Opcao> opcoes) {
        this.opcoes = opcoes;
    }
}
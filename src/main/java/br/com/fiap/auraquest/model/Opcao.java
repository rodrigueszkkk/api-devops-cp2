package br.com.fiap.auraquest.model;

public class Opcao {
    private long id;
    private String textoOpcao;
    private String skillAssociada;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTextoOpcao() {
        return textoOpcao;
    }

    public void setTextoOpcao(String textoOpcao) {
        this.textoOpcao = textoOpcao;
    }

    public String getSkillAssociada() {
        return skillAssociada;
    }

    public void setSkillAssociada(String skillAssociada) {
        this.skillAssociada = skillAssociada;
    }
}
package br.com.fiap.auraquest.dto;

public class OpcaoResponseDto {
    private long id;
    private String textoOpcao;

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
}
package br.com.fiap.auraquest.model;

public class Trilha {

    private long id;
    private String titulo;
    private String descricao;
    private String tipo; // "Upskilling" ou "Bem-Estar"

    public Trilha() {}

    public Trilha(long id, String titulo, String descricao, String tipo) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
    }
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
package br.com.fiap.auraquest.model;

public class Usuario {

    private long id;
    private String nome;
    private String email;
    private int pontosXp;


    public Usuario() {}

    public Usuario(long id, String nome, String email, int pontosXp) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.pontosXp = pontosXp;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPontosXp() {
        return pontosXp;
    }

    public void setPontosXp(int pontosXp) {
        this.pontosXp = pontosXp;
    }
}
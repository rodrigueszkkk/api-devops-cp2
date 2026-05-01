package br.com.fiap.auraquest.dto;

import jakarta.validation.constraints.NotNull;

public class MissaoCadastroDto {

    @NotNull(message = "ID do Usuário não pode ser nulo")
    private Long idUsuario;

    @NotNull(message = "ID da Trilha não pode ser nulo")
    private Long idTrilha;

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdTrilha() {
        return idTrilha;
    }

    public void setIdTrilha(Long idTrilha) {
        this.idTrilha = idTrilha;
    }
}
package br.com.fiap.auraquest.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class RespostaCadastroDto {

    @NotNull(message = "ID do Usuário é obrigatório")
    private Long idUsuario;

    @NotEmpty(message = "É preciso selecionar ao menos uma opção")
    private List<Long> idsOpcoes;

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public List<Long> getIdsOpcoes() {
        return idsOpcoes;
    }

    public void setIdsOpcoes(List<Long> idsOpcoes) {
        this.idsOpcoes = idsOpcoes;
    }
}
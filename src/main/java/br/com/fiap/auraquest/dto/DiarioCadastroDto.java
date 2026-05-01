package br.com.fiap.auraquest.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class DiarioCadastroDto {

    @NotNull(message = "ID do Usuário não pode ser nulo")
    private Long idUsuario;

    @NotNull(message = "Sentimento é obrigatório")
    @Min(value = 1, message = "Sentimento deve ser no mínimo 1")
    @Max(value = 4, message = "Sentimento deve ser no máximo 4")
    private Integer sentimento;

    private String feedback;

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getSentimento() {
        return sentimento;
    }

    public void setSentimento(Integer sentimento) {
        this.sentimento = sentimento;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
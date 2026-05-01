package br.com.fiap.auraquest.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MissaoProgressoDto {

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer progresso;

    public Integer getProgresso() {
        return progresso;
    }
    public void setProgresso(Integer progresso) {
        this.progresso = progresso;
    }
}
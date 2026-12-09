package com.prova.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.prova.entity.Priority;
import com.prova.entity.Status;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record OrderRequest(
        @NotNull
        @JsonProperty("titulo")
        String title,
        @JsonProperty("descricao")
        String description,
        @NotNull
        String local,
        @NotNull
        @JsonProperty("prioridade")
        Priority priority,
        @NotNull
        @JsonProperty("categoriaId")
        Long categoryId
) {
}
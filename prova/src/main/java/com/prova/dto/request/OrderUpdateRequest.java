package com.prova.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.prova.entity.Priority;
import com.prova.entity.Status;
import jakarta.validation.constraints.NotNull;

public record OrderUpdateRequest(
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
        Status status,
        @NotNull
        @JsonProperty("categoriaId")
        Long categoryId
) {
}

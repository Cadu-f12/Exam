package com.prova.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.prova.entity.Category;
import com.prova.entity.Priority;
import com.prova.entity.Status;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        @JsonProperty("titulo")
        String title,
        @JsonProperty("descricao")
        String description,
        String local,
        @JsonProperty("prioridade")
        Priority priority,
        Status status,
        @JsonProperty("dataAbertura")
        LocalDateTime dateTime,
        @JsonProperty("categoria")
        CategoryName category
) {
}

package com.prova.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CategoryResponse(
        Long id,
        @JsonProperty("nome")
        String name,
        @JsonProperty("descricao")
        String description
) {
}

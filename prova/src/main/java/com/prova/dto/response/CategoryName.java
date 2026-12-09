package com.prova.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CategoryName(
        Long id,
        @JsonProperty("nome")
        String name
) {
}

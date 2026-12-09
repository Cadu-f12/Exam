package com.prova.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record CategoryRequest(
        @NotNull
        @JsonProperty("nome")
        String name,
        @JsonProperty("descricao")
        String description
) {

        @Override
        public String toString() {
                return "CategoryRequest{" +
                        "name='" + name + '\'' +
                        ", description='" + description + '\'' +
                        '}';
        }
}
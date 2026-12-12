package com.shopassist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.JsonNode;

public record ClaudeMessageResponse(
        String id,
        String type,
        String role,
        JsonNode content,
        String model,

        @JsonProperty("stop_reason")
        String stopReason,

        Usage usage
) {

    public record Usage(
            @JsonProperty("input_tokens")
            int inputTokens,

            @JsonProperty("output_tokens")
            int outputTokens
    ) {
    }
}

package com.shopassist.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import tools.jackson.databind.JsonNode;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ClaudeMessageRequest(
        String model,
        int max_tokens,
        List<Message> messages,
        String system
) {

    public record Message(
            String role,
            JsonNode content
    ) {
    }
}

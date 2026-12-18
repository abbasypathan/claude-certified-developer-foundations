package com.shopassist.processor;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;

@Component
public class ClaudeResponseProcessor {

    public String extractText(JsonNode content) {

        if (content == null || !content.isArray()) {
            return "";
        }

        StringBuilder response = new StringBuilder();
        boolean hasText = false;

        for (JsonNode block : content) {

            String type = block.path("type").asText();

            if ("text".equals(type)) {
                if (hasText) {
                    response.append('\n');
                }
                response.append(
                        block.path("text").asText("")
                );
                hasText = true;
            }
        }

        return response.toString();
    }
}
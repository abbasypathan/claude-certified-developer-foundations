package com.shopassist.builder;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Base64;
import java.util.List;
import java.util.Map;

@Component
public class ClaudeContentBuilder {

    private final ObjectMapper objectMapper;

    public ClaudeContentBuilder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public JsonNode text(String value) {
        return objectMapper.valueToTree(
                List.of(Map.of(
                        "type", "text",
                        "text", value
                ))
        );
    }

    public JsonNode textAndImage(
            String question,
            byte[] imageBytes,
            String mediaType) {

        String base64 = Base64.getEncoder()
                .encodeToString(imageBytes);

        Map<String, Object> textBlock = Map.of(
                "type", "text",
                "text", question
        );

        Map<String, Object> imageBlock = Map.of(
                "type", "image",
                "source", Map.of(
                        "type", "base64",
                        "media_type", mediaType,
                        "data", base64
                )
        );

        return objectMapper.valueToTree(
                List.of(textBlock, imageBlock)
        );
    }
}

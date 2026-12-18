package com.shopassist.dto;

public record ChatResponse(
        String answer,
        String model,
        int inputTokens,
        int outputTokens
) {
}

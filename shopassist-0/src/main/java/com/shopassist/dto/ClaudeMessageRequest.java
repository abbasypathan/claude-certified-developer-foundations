package com.shopassist.dto;

import java.util.List;

public record ClaudeMessageRequest(
        String model,
        int max_tokens,
        List<Message> messages
) {

    public record Message(
            String role,
            String content
    ) {
    }
}

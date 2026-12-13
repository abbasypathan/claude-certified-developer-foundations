package com.shopassist.service;

import com.shopassist.config.ClaudeConfig;
import com.shopassist.dto.ClaudeMessageRequest;
import com.shopassist.dto.ClaudeMessageResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;

@Service
public class ClaudeService {

    private final WebClient webClient;
    private final ClaudeConfig config;

    public ClaudeService(
            WebClient claudeWebClient,
            ClaudeConfig config) {

        this.webClient = claudeWebClient;
        this.config = config;
    }

    public ClaudeMessageResponse askClaude(String question) {

        // Step 1: Construct the request
        ClaudeMessageRequest request =
                new ClaudeMessageRequest(
                        config.model(),
                        config.maxTokens(),
                        List.of(
                                new ClaudeMessageRequest.Message(
                                        "user",
                                        question
                                )
                        )
                );

        // Step 2: Send HTTP POST request
        return webClient.post()

                // Anthropic endpoint
                .uri("/v1/messages")

                // Request body
                .bodyValue(request)

                // Handle HTTP errors
                .retrieve()

                // Convert JSON response into Java DTO
                .bodyToMono(ClaudeMessageResponse.class)

                // Wait for response (synchronous approach)
                .block(Duration.ofSeconds(60));
    }
}

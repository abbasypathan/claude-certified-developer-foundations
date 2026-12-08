package com.shopassist.service;

import com.shopassist.config.ClaudeConfig;
import com.shopassist.config.ClaudeTaskType;
import com.shopassist.dto.ClaudeMessageRequest;
import com.shopassist.dto.ClaudeMessageResponse;
import com.shopassist.router.ClaudeModelSelector;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;

@Service
@Slf4j
public class ClaudeService {

    private final ClaudeModelSelector modelSelector;
    private final WebClient webClient;
    private final ClaudeConfig claudeConfig;

    public ClaudeService(
            ClaudeModelSelector modelSelector,
            WebClient webClient,
            ClaudeConfig claudeConfig) {

        this.modelSelector = modelSelector;
        this.webClient = webClient;
        this.claudeConfig = claudeConfig;
    }

    public ClaudeMessageResponse sendMessage(
            String question,
            ClaudeTaskType taskType) {

        String selectedModel =
                modelSelector.selectModel(taskType);

        ClaudeMessageRequest request =
                new ClaudeMessageRequest(
                        selectedModel,
                        claudeConfig.getApi().getMaxTokens(),
                        List.of(
                                new ClaudeMessageRequest.Message(
                                        "user",
                                        question
                                )
                        )
                );
        log.info("Sending request to Claude with request {}", request);
        return webClient.post()
                .uri("/v1/messages")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ClaudeMessageResponse.class)
                .block(Duration.ofSeconds(60));
    }
}
package com.shopassist.controller;

import com.shopassist.config.ClaudeTaskType;
import com.shopassist.dto.ChatRequest;
import com.shopassist.dto.ChatResponse;
import com.shopassist.dto.ClaudeMessageResponse;
import com.shopassist.service.ClaudeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shopassist")
public class ShopAssistController {

    private final ClaudeService claudeService;

    public ShopAssistController(ClaudeService claudeService) {
        this.claudeService = claudeService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {

        ClaudeMessageResponse response =
                claudeService.sendMessage(request.question(),ClaudeTaskType.CLASSIFICATION);

        return toChatResponse(response);
    }

    @PostMapping("/classify")
    public ResponseEntity<ChatResponse> classify(
            @RequestBody ChatRequest request) {

        ClaudeMessageResponse response = claudeService.sendMessage(
                request.question(),
                ClaudeTaskType.CLASSIFICATION
        );
        return toChatResponse(response);
    }

    @PostMapping("/analyze")
    public ResponseEntity<ChatResponse> analyze(
            @RequestBody ChatRequest request) {

        ClaudeMessageResponse response = claudeService.sendMessage(
                request.question(),
                ClaudeTaskType.COMPLEX
        );

        return toChatResponse(response);
    }

    private ResponseEntity<ChatResponse> toChatResponse(
            ClaudeMessageResponse response) {
        String answer = response.content()
                .stream()
                .filter(content -> "text".equals(content.type()))
                .map(ClaudeMessageResponse.Content::text)
                .filter(text -> text != null)
                .reduce((first, second) -> first + "\n" + second)
                .orElse("");

        ChatResponse chatResponse = new ChatResponse(
                answer,
                response.model(),
                response.usage().inputTokens(),
                response.usage().outputTokens()
        );

        return ResponseEntity.ok(chatResponse);
    }
}

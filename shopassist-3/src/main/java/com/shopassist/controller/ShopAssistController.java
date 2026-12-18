package com.shopassist.controller;

import com.shopassist.config.ClaudeTaskType;
import com.shopassist.dto.ChatRequest;
import com.shopassist.dto.ChatResponse;
import com.shopassist.dto.ClaudeMessageResponse;
import com.shopassist.processor.ClaudeResponseProcessor;
import com.shopassist.service.ClaudeService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/shopassist")
public class ShopAssistController {

    private final ClaudeService claudeService;
    private final ClaudeResponseProcessor responseProcessor;

    public ShopAssistController(
            ClaudeService claudeService,
            ClaudeResponseProcessor responseProcessor) {
        this.claudeService = claudeService;
        this.responseProcessor = responseProcessor;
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

    @PostMapping(
            value = "/image-analyze",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ChatResponse> analyzeImage(
            @RequestPart("image") MultipartFile image,
            @RequestPart("question") String question) throws IOException {

        ClaudeMessageResponse response =  claudeService.analyzeImage(
                question,
                ClaudeTaskType.COMPLEX,
                image.getBytes(),
                image.getContentType()
        );
        return toChatResponse(response);
    }

    private ResponseEntity<ChatResponse> toChatResponse(
            ClaudeMessageResponse response) {
        String answer = responseProcessor.extractText(response.content());

        ChatResponse chatResponse = new ChatResponse(
                answer,
                response.model(),
                response.usage().inputTokens(),
                response.usage().outputTokens()
        );

        return ResponseEntity.ok(chatResponse);
    }
}

package com.shopassist.controller;

import com.shopassist.config.GeminiTaskType;
import com.shopassist.dto.ChatRequest;
import com.shopassist.dto.ChatResponse;
import com.shopassist.service.GeminiService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/shopassist")
public class ShopAssistController {

    private final GeminiService geminiService;

    public ShopAssistController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {
        return ResponseEntity.ok(
                geminiService.sendMessage(
                        request.question(),
                        GeminiTaskType.CLASSIFICATION
                )
        );
    }

    @PostMapping("/classify")
    public ResponseEntity<ChatResponse> classify(
            @RequestBody ChatRequest request) {
        return ResponseEntity.ok(
                geminiService.sendMessage(
                        request.question(),
                        GeminiTaskType.CLASSIFICATION
                )
        );
    }

    @PostMapping("/analyze")
    public ResponseEntity<ChatResponse> analyze(
            @RequestBody ChatRequest request) {
        return ResponseEntity.ok(
                geminiService.sendMessage(
                        request.question(),
                        GeminiTaskType.COMPLEX
                )
        );
    }

    @PostMapping(
            value = "/image-analyze",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ChatResponse> analyzeImage(
            @RequestPart("image") MultipartFile image,
            @RequestPart("question") String question) throws IOException {
        return ResponseEntity.ok(
                geminiService.analyzeImage(
                        question,
                        GeminiTaskType.COMPLEX,
                        image.getBytes(),
                        image.getContentType()
                )
        );
    }
}

package com.shopassist.controller;

import com.shopassist.service.GeminiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/shopassist")
public class ShopAssistController {

    private final GeminiService geminiService;

    public ShopAssistController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        String answer = geminiService.generateContent(question);

        return Map.of("answer", answer);
    }
}

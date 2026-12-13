package com.shopassist.service;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import com.shopassist.config.GeminiConfig;
import com.shopassist.config.GeminiTaskType;
import com.shopassist.dto.ChatResponse;
import com.shopassist.router.GeminiModelSelector;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;
    private final GeminiConfig config;
    private final GeminiModelSelector modelSelector;

    public GeminiService(
            Client client,
            GeminiConfig config,
            GeminiModelSelector modelSelector) {
        this.client = client;
        this.config = config;
        this.modelSelector = modelSelector;
    }

    public ChatResponse sendMessage(String question, GeminiTaskType taskType) {
        Content content = Content.fromParts(Part.fromText(question));
        return generate(content, taskType);
    }

    public ChatResponse analyzeImage(
            String question,
            GeminiTaskType taskType,
            byte[] imageBytes,
            String mediaType) {
        Content content = Content.fromParts(
                Part.fromText(question),
                Part.fromBytes(imageBytes, mediaType)
        );
        return generate(content, taskType);
    }

    private ChatResponse generate(Content content, GeminiTaskType taskType) {
        String model = modelSelector.selectModel(taskType);

        GenerateContentConfig generationConfig =
                GenerateContentConfig.builder()
                        .maxOutputTokens(config.getMaxOutputTokens())
                        .build();

        GenerateContentResponse response = client.models.generateContent(
                model,
                content,
                generationConfig
        );

        String answer = response.text() == null ? "" : response.text();

        int inputTokens = response.usageMetadata()
                .flatMap(metadata -> metadata.promptTokenCount())
                .orElse(0);

        int outputTokens = response.usageMetadata()
                .flatMap(metadata -> metadata.candidatesTokenCount())
                .orElse(0);

        return new ChatResponse(answer, model, inputTokens, outputTokens);
    }
}
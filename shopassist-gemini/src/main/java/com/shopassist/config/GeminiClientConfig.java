package com.shopassist.config;

import com.google.genai.Client;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiClientConfig {

    @Bean
    public Client geminiClient(GeminiConfig config) {
        return Client.builder()
                .apiKey(config.getApiKey())
                .build();
    }
}

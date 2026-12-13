package com.shopassist.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "gemini")
public class GeminiConfig {

    private String apiKey;
    private Integer maxOutputTokens = 500;
    private Models models = new Models();

    @Getter
    @Setter
    public static class Models {
        private String classification;
        private String general;
        private String complex;
    }
}

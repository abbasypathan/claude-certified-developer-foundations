package com.shopassist.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "anthropic.api")
public record ClaudeConfig(
        String url,
        String key,
        String version,
        String model,
        Integer maxTokens
) {
}

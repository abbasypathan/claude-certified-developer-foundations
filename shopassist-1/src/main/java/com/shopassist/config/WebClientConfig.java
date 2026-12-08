package com.shopassist.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient claudeWebClient(
            WebClient.Builder builder,
            ClaudeConfig config) {

        return builder
                .baseUrl(config.url())
                .defaultHeader(
                        "x-api-key",
                        config.key()
                )
                .defaultHeader(
                        "anthropic-version",
                        config.version()
                )
                .defaultHeader(
                        "Content-Type",
                        "application/json"
                )
                .build();
    }
}

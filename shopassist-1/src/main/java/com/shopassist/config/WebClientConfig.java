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
                .baseUrl(config.getApi().getUrl())
                .defaultHeader(
                        "x-api-key",
                        config.getApi().getKey()
                )
                .defaultHeader(
                        "anthropic-version",
                        config.getApi().getVersion()
                )
                .defaultHeader(
                        "Content-Type",
                        "application/json"
                )
                .build();
    }
}

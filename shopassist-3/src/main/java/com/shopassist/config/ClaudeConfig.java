package com.shopassist.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "anthropic")
public class ClaudeConfig {

    private Api api = new Api();
    private Models models = new Models();

    @Getter
    @Setter
    public static class Api {
        private String url;
        private String key;
        private String version;
        private Integer maxTokens;
    }

    @Getter
    @Setter
    public static class Models {
        private String defaultModel;
        private String classification;
        private String general;
        private String complex;
    }
}

package com.shopassist.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "anthropic")
public class AnthropicModelsProperties {

    private Models models = new Models();

    @Getter
    @Setter
    public static class Models {
        private String defaultModel;
        private String classification;
        private String general;
        private String complex;
    }
}

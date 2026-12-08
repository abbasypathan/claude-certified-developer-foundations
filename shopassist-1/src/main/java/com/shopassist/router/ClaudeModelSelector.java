package com.shopassist.router;

import com.shopassist.config.AnthropicModelsProperties;
import com.shopassist.config.ClaudeTaskType;
import org.springframework.stereotype.Service;

@Service
public class ClaudeModelSelector {

    private final AnthropicModelsProperties properties;

    public ClaudeModelSelector(
            AnthropicModelsProperties properties) {
        this.properties = properties;
    }

    public String selectModel(ClaudeTaskType taskType) {

        return switch (taskType) {

            case CLASSIFICATION ->
                    properties.getModels().getClassification();

            case GENERAL ->
                    properties.getModels().getGeneral();

            case COMPLEX ->
                    properties.getModels().getComplex();
        };
    }
}

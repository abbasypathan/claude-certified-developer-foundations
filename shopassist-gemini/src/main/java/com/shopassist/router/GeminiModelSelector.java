package com.shopassist.router;

import com.shopassist.config.GeminiConfig;
import com.shopassist.config.GeminiTaskType;
import org.springframework.stereotype.Service;

@Service
public class GeminiModelSelector {

    private final GeminiConfig config;

    public GeminiModelSelector(GeminiConfig config) {
        this.config = config;
    }

    public String selectModel(GeminiTaskType taskType) {
        return switch (taskType) {
            case CLASSIFICATION -> config.getModels().getClassification();
            case GENERAL -> config.getModels().getGeneral();
            case COMPLEX -> config.getModels().getComplex();
        };
    }
}
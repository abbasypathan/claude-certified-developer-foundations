package com.shopassist.router;

import com.shopassist.config.ClaudeConfig;
import com.shopassist.config.ClaudeTaskType;
import org.springframework.stereotype.Service;

@Service
public class ClaudeModelSelector {

    private final ClaudeConfig config;

    public ClaudeModelSelector(ClaudeConfig config) {
        this.config = config;
    }

    public String selectModel(ClaudeTaskType taskType) {

        return switch (taskType) {

            case CLASSIFICATION ->
                    config.getModels().getClassification();

            case GENERAL ->
                    config.getModels().getGeneral();

            case COMPLEX ->
                    config.getModels().getComplex();
        };
    }
}

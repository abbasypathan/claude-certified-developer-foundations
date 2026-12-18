package com.shopassist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChatRequest(

        @NotBlank(message = "Question cannot be empty")

        @Size(
                max = 10000,
                message = "Question cannot exceed 10000 characters"
        )
        String question

) {
}

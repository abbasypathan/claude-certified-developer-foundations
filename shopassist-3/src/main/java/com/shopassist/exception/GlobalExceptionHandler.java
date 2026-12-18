package com.shopassist.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException ex) {

        return ResponseEntity.badRequest().body(
                Map.of(
                        "error", "VALIDATION_ERROR",
                        "message", "Please provide a valid question"
                )
        );
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<?> handleClaudeApiError(
            WebClientResponseException ex) {

        log.error("HTTP Status: {}", ex.getStatusCode());
        log.error("Response Body: {}", ex.getResponseBodyAsString());
        log.error("Response Headers: {}", ex.getHeaders());

        return ResponseEntity.status(
                HttpStatus.BAD_GATEWAY
        ).body(
                Map.of(
                        "error", "CLAUDE_API_ERROR",
                        "message", "Unable to get response from Claude"
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericError(Exception ex) {

        return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
        ).body(
                Map.of(
                        "error", "INTERNAL_SERVER_ERROR",
                        "message", "Something went wrong"
                )
        );
    }
}

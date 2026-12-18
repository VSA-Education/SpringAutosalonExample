package com.example.autosalon.advices;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.io.Serializable;
import java.time.Instant;
import java.util.Map;

@ControllerAdvice
public class GlobalResponseExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Serializable>> responseStatusExceptionHandler(ResponseStatusException exception){
        var body = Map.of(
                "timestamp", Instant.now(),
                "reason", exception.getReason()==null?"error":exception.getReason(),
                "status", exception.getStatusCode()
        );
        return ResponseEntity
                .status(exception.getStatusCode())
                .body(body);
    }
}

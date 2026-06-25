package com.example.demo.error;

import com.example.demo.adapters.thirdparty.exception.ThirdPartyException;
import com.example.demo.adapters.thirdparty.exception.ThirdPartyNotFoundException;
import com.example.demo.exception.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ThirdPartyNotFoundException.class)
    ResponseEntity<?> handleNotFound(ThirdPartyNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "code", ex.getCode(),
                        "type", ex.getType(),
                        "message", ex.getMessage()));
    }

    @ExceptionHandler(ThirdPartyException.class)
    ResponseEntity<?> handleError(ThirdPartyException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    ResponseEntity<?> handleBadRequest(BadRequestException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", ex.getMessage()));
    }
}

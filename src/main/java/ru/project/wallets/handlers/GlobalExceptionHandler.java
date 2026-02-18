package ru.project.wallets.handlers;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

/**
 * Class GlobalExceptionHandler.
 * @author Mustafa
 * @version 1.0.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Method that handles invalid JSON.
     * @param ex exception.
     * @return ResponseEntity with code and with explanation of error.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleInvalidJson(HttpMessageNotReadableException ex) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("error", "Invalid JSON body"));
    }
}

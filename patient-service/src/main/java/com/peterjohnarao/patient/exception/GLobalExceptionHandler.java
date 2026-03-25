package com.peterjohnarao.patient.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@ControllerAdvice
public class GLobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        log.warn(ex.getMessage());
        return ResponseEntity.badRequest()
                .body(ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .collect(Collectors.toMap(
                                FieldError::getField,
                                e -> Optional.ofNullable(e.getDefaultMessage()).orElse("N/A"),
                                (existing, replacement) -> existing
                        )));
    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistException(EmailAlreadyExistException ex) {
        log.warn(ex.getMessage());
        return ResponseEntity.badRequest()
                .body(commonExceptionMessage(ex.getMessage()));
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePatientNotFoundException(PatientNotFoundException ex) {
        log.warn(ex.getMessage());
        return ResponseEntity.badRequest()
                .body(commonExceptionMessage(ex.getMessage()));
    }

    private HashMap<String, String> commonExceptionMessage(String message) {
        return new HashMap<>() {{
            put("message", message);
        }};
    }
}

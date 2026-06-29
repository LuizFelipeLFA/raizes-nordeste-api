package com.lipao.trabalhobackend.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardError> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        StandardError error = new StandardError();
        error.setError("VALIDACAO");
        error.setMessage("Existem campos inválidos na requisição.");
        error.setTimestamp(LocalDateTime.now());
        error.setPath(request.getRequestURI());
        error.setRequestId(UUID.randomUUID().toString());

        error.setDetails(
                ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(fieldError -> new StandardError.ErrorDetail(
                                fieldError.getField(),
                                fieldError.getDefaultMessage()
                        ))
                        .collect(Collectors.toList())
        );

        return ResponseEntity.unprocessableEntity().body(error);
    }

    // Captura as excecoes lancadas pela camada de Service
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<StandardError> handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
        StandardError error = new StandardError();
        error.setError("REGRA_DE_NEGOCIO");
        error.setMessage(ex.getMessage());
        error.setTimestamp(LocalDateTime.now());
        error.setPath(request.getRequestURI());
        error.setRequestId(UUID.randomUUID().toString());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
}
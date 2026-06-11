package com.utnmdp.recuperatorio.common;

import com.utnmdp.recuperatorio.common.exceptions.RecursoExistenteException;
import com.utnmdp.recuperatorio.common.exceptions.RecursoNoEncontradoException;
import com.utnmdp.recuperatorio.common.exceptions.ReglaNegocioException;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(LocalDateTime.now(), message));
    }

    @ExceptionHandler({RecursoExistenteException.class, RecursoNoEncontradoException.class, ReglaNegocioException.class})
    public ResponseEntity<ErrorResponse> handleRecursoExistenteException(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
    }
}

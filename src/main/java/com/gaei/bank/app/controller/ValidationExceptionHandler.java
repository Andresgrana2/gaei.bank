package com.gaei.bank.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gaei.bank.app.controller.dto.ClientRequest;
import com.gaei.bank.app.controller.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.util.stream.Collectors;

@RestControllerAdvice
@Log4j2
public class ValidationExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(@NonNull MethodArgumentNotValidException ex, @NonNull HttpHeaders headers, @NonNull HttpStatusCode status, @NonNull WebRequest request) {
        String idTx = extractIdTxFromRequest(request);
        String errors = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(". "));
        log.error("Validation errors: {} - idTx: {}", errors, idTx);
        ErrorResponse errorResponse = new ErrorResponse(idTx, errors);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    private String extractIdTxFromRequest(WebRequest request) {
        if (request instanceof ServletWebRequest servletWebRequest) {
            try {
                HttpServletRequest servletRequest = servletWebRequest.getRequest();
                if (servletRequest instanceof ContentCachingRequestWrapper wrapper && wrapper.getContentAsByteArray().length > 0) {
                    return new ObjectMapper().readValue(wrapper.getContentAsByteArray(), ClientRequest.class).getIdTx();
                }
            } catch (IOException e) {
                log.warn("Could not extract idTx from request body during validation error", e);
            }
        }
        return null;
    }
}

package com.gaei.bank.app.web.rest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gaei.bank.app.web.rest.controller.dto.ClientRequest;
import com.gaei.bank.app.web.rest.controller.dto.ErrorResponse;
import com.gaei.bank.app.service.ClientAlreadyExistsException;
import com.gaei.bank.app.service.ClientNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.util.stream.Collectors;

@RestControllerAdvice
@Log4j2
public class RestExceptionHandler {

    @ExceptionHandler(ClientAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleClientAlreadyExistsException(ClientAlreadyExistsException ex, WebRequest request) {
        String idTx = extractIdTxFromRequest(request);
        log.error("ClientAlreadyExistsException: {} - idTx: {}", ex.getMessage(), idTx);
        ErrorResponse errorResponse = new ErrorResponse(idTx, ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleClientNotFoundException(ClientNotFoundException ex, WebRequest request) {
        String idTx = extractIdTxFromRequest(request);
        log.error("ClientNotFoundException: {} - idTx: {}", ex.getMessage(), idTx);
        ErrorResponse errorResponse = new ErrorResponse(idTx, ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<ErrorResponse> handleMethodArgumentNotValid( MethodArgumentNotValidException ex,
                                                                          WebRequest request) {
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
                log.warn("Could not extract idTx from request body", e);
            }
        }
        return null;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        String idTx = extractIdTxFromRequest(request);
        log.error("An unexpected error occurred: {} - idTx: {}", ex.getMessage(), idTx, ex);
        ErrorResponse errorResponse = new ErrorResponse(idTx, "Ocurrió un error inesperado. Por favor, inténtelo de nuevo más tarde.");
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }




}

package com.gaei.bank.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gaei.bank.app.controller.dto.ClientRequest;
import com.gaei.bank.app.controller.dto.ErrorResponse;
import com.gaei.bank.app.service.ClientAlreadyExistsException;
import com.gaei.bank.app.service.ClientNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;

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
}

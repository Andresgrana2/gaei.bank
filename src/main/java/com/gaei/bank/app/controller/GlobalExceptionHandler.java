package com.gaei.bank.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gaei.bank.app.controller.dto.ClientRequest;
import com.gaei.bank.app.controller.dto.ErrorResponse;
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
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        String idTx = extractIdTxFromRequest(request);
        log.error("An unexpected error occurred: {} - idTx: {}", ex.getMessage(), idTx, ex);
        ErrorResponse errorResponse = new ErrorResponse(idTx, "Ocurrió un error inesperado. Por favor, inténtelo de nuevo más tarde.");
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private String extractIdTxFromRequest(WebRequest request) {
        if (request instanceof ServletWebRequest servletWebRequest) {
            try {
                HttpServletRequest servletRequest = servletWebRequest.getRequest();
                if (servletRequest instanceof ContentCachingRequestWrapper wrapper && wrapper.getContentAsByteArray().length > 0) {
                    return new ObjectMapper().readValue(wrapper.getContentAsByteArray(), ClientRequest.class).getIdTx();
                }
            } catch (IOException e) {
                log.warn("Could not extract idTx from request body during global error handling", e);
            }
        }
        return null;
    }
}

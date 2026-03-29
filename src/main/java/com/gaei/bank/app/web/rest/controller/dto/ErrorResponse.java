package com.gaei.bank.app.web.rest.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String idTx;
    private String error;
}

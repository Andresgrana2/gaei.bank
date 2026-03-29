package com.gaei.bank.app.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SuccessResponse {
    private String idTx;
    private String mensaje;
}

package com.gaei.bank.app.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientRequest {
    @NotEmpty(message = "El campo idTx es obligatorio")
    private String idTx;
    @NotEmpty(message = "El campo tipoDocumento es obligatorio")
    private String tipoDocumento;
    @NotEmpty(message = "El campo numeroDocumento es obligatorio")
    private String numeroDocumento;
    @NotEmpty(message = "El campo primerNombre es obligatorio")
    private String primerNombre;
    private String segundoNombre;
    @NotEmpty(message = "El campo primerApellido es obligatorio")
    private String primerApellido;
    private String segundoApellido;
    @NotNull(message = "El campo telefono es obligatorio")
    private Integer telefono;
    @NotEmpty(message = "El campo correElectronico es obligatorio")
    @Email(message = "El campo correElectronico no cumple con la estructura de un correo electrónico válido")
    private String correElectronico;
}

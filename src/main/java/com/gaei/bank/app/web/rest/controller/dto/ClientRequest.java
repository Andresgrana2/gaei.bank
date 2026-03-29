package com.gaei.bank.app.web.rest.controller.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gaei.bank.app.web.util.OnCreateValid;
import com.gaei.bank.app.web.util.OnUpdateValid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClientRequest {
    @NotEmpty(message = "El campo idTx es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String idTx;
    @NotEmpty(message = "El campo tipoDocumento es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String tipoDocumento;
    @NotEmpty(message = "El campo numeroDocumento es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String numeroDocumento;
    @NotEmpty(message = "El campo primerNombre es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String primerNombre;
    private String segundoNombre;
    @NotEmpty(message = "El campo primerApellido es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String primerApellido;
    private String segundoApellido;
    @NotNull(message = "El campo telefono es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private Integer telefono;
    @NotEmpty(message = "El campo correElectronico es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    @Email(message = "El campo correElectronico no cumple con la estructura de un correo electrónico válido",
            groups = {OnCreateValid.class, OnUpdateValid.class})
    private String correElectronico;
}

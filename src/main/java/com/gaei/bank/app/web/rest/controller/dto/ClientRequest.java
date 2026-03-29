package com.gaei.bank.app.web.rest.controller.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("idTx")
    @NotEmpty(message = "El campo idTx es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String txId;
    @JsonProperty("tipoDocumento")
    @NotEmpty(message = "El campo tipoDocumento es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String documentType;
    @JsonProperty("numeroDocumento")
    @NotEmpty(message = "El campo numeroDocumento es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String documentNumber;
    @JsonProperty("primerNombre")
    @NotEmpty(message = "El campo primerNombre es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String firstName;
    @JsonProperty("segundoNombre")
    private String middleName;
    @JsonProperty("primerApellido")
    @NotEmpty(message = "El campo primerApellido es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private String lastName;
    @JsonProperty("segundoApellido")
    private String secondLastName;
    @JsonProperty("telefono")
    @NotNull(message = "El campo telefono es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    private Integer phoneNumber;
    @JsonProperty("correElectronico")
    @NotEmpty(message = "El campo correElectronico es obligatorio", groups = {OnCreateValid.class, OnUpdateValid.class})
    @Email(message = "El campo correElectronico no cumple con la estructura de un correo electrónico válido",
            groups = {OnCreateValid.class, OnUpdateValid.class})
    private String email;
}

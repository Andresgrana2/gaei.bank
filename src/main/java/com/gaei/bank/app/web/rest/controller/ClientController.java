package com.gaei.bank.app.web.rest.controller;

import com.gaei.bank.app.web.rest.controller.dto.ClientRequest;
import com.gaei.bank.app.web.rest.controller.dto.SuccessResponse;
import com.gaei.bank.app.mappers.ClientMapper;
import com.gaei.bank.app.model.Client;
import com.gaei.bank.app.service.ClientService;
import com.gaei.bank.app.web.util.OnCreateValid;
import com.gaei.bank.app.web.util.OnUpdateValid;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Log4j2
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;
    private final ClientMapper clientMapper;

    @PostMapping("/guardarCliente")
    public ResponseEntity<SuccessResponse> guardarCliente(@Validated(OnCreateValid.class)  @RequestBody ClientRequest clientRequest) {
        log.info("Request recibido para guardarCliente: {}", clientRequest);

        Client client = clientMapper.clientRequestToClient(clientRequest);
        clientService.saveClient(client);

        String successMsg = String.format("Cliente %s almacenado de forma exitosa.", clientRequest.getNumeroDocumento());
        log.info("Response enviado: {}", successMsg);
        return new ResponseEntity<>(new SuccessResponse(clientRequest.getIdTx(), successMsg), HttpStatus.OK);
    }

    @PostMapping("/actualizarCliente")
    public ResponseEntity<SuccessResponse> actualizarCliente(@Validated(OnUpdateValid.class) @RequestBody ClientRequest clientRequest) {
        log.info("Request recibido para actualizarCliente: {}", clientRequest);

        Client client = clientMapper.clientRequestToClient(clientRequest);
        clientService.updateClient(client);

        String successMsg = String.format("Cliente %s actualizado de forma exitosa.", clientRequest.getNumeroDocumento());
        log.info("Response enviado: {}", successMsg);
        return new ResponseEntity<>(new SuccessResponse(clientRequest.getIdTx(), successMsg), HttpStatus.OK);
    }

    @GetMapping("/consultarCliente/{tipoDocumento}_{numeroDocumento}")
    public ResponseEntity<Client> consultarCliente(@PathVariable String tipoDocumento, @PathVariable String numeroDocumento) {
        log.info("Request recibido para consultarCliente: {} {}", tipoDocumento, numeroDocumento);

        Client client = clientService.getClient(tipoDocumento, numeroDocumento);

        log.info("Response enviado: {}", client);
        return new ResponseEntity<>(client, HttpStatus.OK);
    }
}

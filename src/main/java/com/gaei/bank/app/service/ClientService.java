package com.gaei.bank.app.service;

import com.gaei.bank.app.model.Client;
import com.gaei.bank.app.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientService {

    private final ClientRepository clientRepository;

    @Transactional(readOnly = true)
    public Client getClient(String tipoDocumento, String numeroDocumento) {
        return findClientOrThrow(tipoDocumento, numeroDocumento);
    }

    public Client saveClient(Client client) {
        clientRepository.findByTipoDocumentoAndNumeroDocumento(client.getTipoDocumento(), client.getNumeroDocumento())
                .ifPresent(c -> {
                    throw new ClientAlreadyExistsException(
                            String.format("Cliente %s %s. Ya se encuentra registrado.", client.getTipoDocumento(), client.getNumeroDocumento())
                    );
                });
        return clientRepository.save(client);
    }

    public Client updateClient(Client clientWithNewData) {
        Client existingClient = findClientOrThrow(clientWithNewData.getTipoDocumento(), clientWithNewData.getNumeroDocumento());

        existingClient.setPrimerNombre(clientWithNewData.getPrimerNombre());
        existingClient.setSegundoNombre(clientWithNewData.getSegundoNombre());
        existingClient.setPrimerApellido(clientWithNewData.getPrimerApellido());
        existingClient.setSegundoApellido(clientWithNewData.getSegundoApellido());
        existingClient.setTelefono(clientWithNewData.getTelefono());
        existingClient.setCorreElectronico(clientWithNewData.getCorreElectronico());
        existingClient.setIdTx(clientWithNewData.getIdTx());

        return clientRepository.save(existingClient);
    }

    private Client findClientOrThrow(String tipoDocumento, String numeroDocumento) {
        return clientRepository.findByTipoDocumentoAndNumeroDocumento(tipoDocumento, numeroDocumento)
                .orElseThrow(() -> new ClientNotFoundException(
                        String.format("Cliente %s %s. No se encuentra registrado.", tipoDocumento, numeroDocumento)
                ));
    }
}

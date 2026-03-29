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
    public Client getClient(String documentType, String documentNumber) {
        return findClientOrThrow(documentType, documentNumber);
    }

    public Client saveClient(Client client) {
        clientRepository.findByDocumentTypeAndDocumentNumber(client.getDocumentType(), client.getDocumentNumber())
                .ifPresent(c -> {
                    throw new ClientAlreadyExistsException(
                            String.format("Cliente %s %s. Ya se encuentra registrado.", client.getDocumentType(), client.getDocumentNumber())
                    );
                });
        return clientRepository.save(client);
    }

    public Client updateClient(Client clientWithNewData) {
        Client existingClient = findClientOrThrow(clientWithNewData.getDocumentType(), clientWithNewData.getDocumentNumber());

        existingClient.setFirstName(clientWithNewData.getFirstName());
        existingClient.setMiddleName(clientWithNewData.getMiddleName());
        existingClient.setLastName(clientWithNewData.getLastName());
        existingClient.setSecondLastName(clientWithNewData.getSecondLastName());
        existingClient.setPhoneNumber(clientWithNewData.getPhoneNumber());
        existingClient.setEmail(clientWithNewData.getEmail());
        existingClient.setTxId(clientWithNewData.getTxId());

        return clientRepository.save(existingClient);
    }

    private Client findClientOrThrow(String documentType, String documentNumber) {
        return clientRepository.findByDocumentTypeAndDocumentNumber(documentType, documentNumber)
                .orElseThrow(() -> new ClientNotFoundException(
                        String.format("Cliente %s %s. No se encuentra registrado.", documentType, documentNumber)
                ));
    }
}

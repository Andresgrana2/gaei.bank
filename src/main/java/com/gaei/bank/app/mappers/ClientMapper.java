package com.gaei.bank.app.mappers;

import com.gaei.bank.app.web.rest.controller.dto.ClientRequest;
import com.gaei.bank.app.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientMapper INSTANCE = Mappers.getMapper(ClientMapper.class);

    Client clientRequestToClient(ClientRequest clientRequest);
}

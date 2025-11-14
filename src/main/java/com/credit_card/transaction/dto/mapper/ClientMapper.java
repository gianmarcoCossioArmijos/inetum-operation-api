package com.credit_card.transaction.dto.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.dto.response.ClientResponse;
import com.credit_card.transaction.entity.Client;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClientMapper {

    @Mapping(target = "clientIdCode", ignore = true)
    @Mapping(source = "documentType", target = "clientDocumentType")
    @Mapping(source = "document", target = "clientDocumentNumber")
    @Mapping(source = "firstName", target = "clientFirstName")
    @Mapping(source = "lastName", target = "clientLastName")
    @Mapping(source = "email", target = "clientEmail")
    Client toEntity(ClientRequest request);
    
    @Mapping(source = "clientIdCode", target = "clientId")
    @Mapping(source = "clientDocumentType", target = "documentType")
    @Mapping(source = "clientDocumentNumber", target = "document")
    @Mapping(source = "clientFirstName", target = "firstName")
    @Mapping(source = "clientLastName", target = "lastName")
    @Mapping(source = "clientEmail", target = "email")
    ClientResponse toResponse(Client client);
}

package com.credit_card.transaction.dto.response;

public record ClientResponse(

    int clientId,
    String documentType,
    String document,
    String firstName,
    String lastName,
    String email
) {}

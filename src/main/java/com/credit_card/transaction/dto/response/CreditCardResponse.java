package com.credit_card.transaction.dto.response;

public record CreditCardResponse(

    int creditCardId,
    String cardNumber,
    String expiration,
    String cvv,
    Boolean status,
    int clientId
){}

package com.credit_card.transaction.dto.response;

public record CreditLineResponse(

    int creditLineId,
    double creditLine,
    double availableAmount,
    String byllingCycle,
    String byllingDate,
    String currency,
    int creditCardId
) {}
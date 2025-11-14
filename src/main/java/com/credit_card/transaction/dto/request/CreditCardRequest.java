package com.credit_card.transaction.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreditCardRequest(

    @NotNull(message = "Credit card number should not be null")
    @NotBlank(message = "Credit card number should not be blank")
    String cardNumber,
    @NotNull(message = "Credit card expiration should not be null")
    @NotBlank(message = "Credit card expiration should not be blank")
    String expiration,
    @NotNull(message = "Credit card cvv should not be null")
    @NotBlank(message = "Credit card cvv should not be blank")
    String cvv,
    @NotNull(message = "Credit card status should not be null")
    Boolean status,
    @NotNull(message = "Credit card client ID should not be null")
    @Positive(message = "Credit card client ID should be a positive number")
    int clientId
){}

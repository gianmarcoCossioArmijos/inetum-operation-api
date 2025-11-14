package com.credit_card.transaction.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreditLineRequest(

    @NotNull(message = "Credit line amount should not be null")
    @Positive(message = "Credit line amount should be a positive number")
    double creditLine,
    @NotNull(message = "Credit line available amount should not be null")
    @Positive(message = "Credit line amount should be a positive number")
    double availableAmount,
    @NotNull(message = "Credit line bylling cycle should not be null")
    @NotBlank(message = "Credit line bylling cycle should not be blank")
    String byllingCycle,
    @NotNull(message = "Credit line bylling date should not be null")
    @NotBlank(message = "Credit line bylling date should not be blank")
    String byllingDate,
    @NotNull(message = "Credit line currency should not be null")
    @NotBlank(message = "Credit line currency should not be blank")
    String currency,
    @NotNull(message = "Credit card related to credit line should not be null")
    CreditCardRequest creditCard
) {}

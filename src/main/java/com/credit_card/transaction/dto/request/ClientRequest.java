package com.credit_card.transaction.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClientRequest(

    @NotNull(message = "Document type should not be null")
    @NotBlank(message = "Document type should not be blank")
    String documentType,
    @NotNull(message = "Document number should not be null")
    @NotBlank(message = "Document number should not be blank")
    @Size(min = 8, max = 8, message = "Document number should contain 8 numbers")
    String document,
    @NotNull(message = "Firstname should not be null")
    @NotBlank(message = "Firstname should not be blank")
    String firstName,
    @NotNull(message = "Lastname should not be null")
    @NotBlank(message = "Lastname should not be blank")
    String lastName,
    @Email(message = "Email should has a valid email format")
    String email
){}

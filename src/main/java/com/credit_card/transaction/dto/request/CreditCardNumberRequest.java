package com.credit_card.transaction.dto.request;


import lombok.*;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditCardNumberRequest {

    private String creditCardNumber;
    private String creditLineCurrency;
}

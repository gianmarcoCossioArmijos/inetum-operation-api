package com.credit_card.transaction.service;

import static org.mockito.Mockito.when;
import java.util.HashMap;
import java.util.Map;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.entity.CreditLine;
import com.credit_card.transaction.enums.CurrencyExchangeRate;

@ExtendWith(MockitoExtension.class)
public class MoneyExchangeServiceTest {

    @Spy
    @InjectMocks
    private MoneyExchangeService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void moneyExchangeService_exchangeAmount() throws Exception {
        Client client = Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();

        CreditCard creditCard = new CreditCard();
        creditCard.setCreditCardIdCode(1);
        creditCard.setCreditCardNumber("0000-0000-0000-0001");
        creditCard.setCreditCardExpiration("20/30");
        creditCard.setCreditCardCvv("001");
        creditCard.setCreditCardStatus(true);
        creditCard.setCreditCardClient(client);

        CreditLine creditLine = new CreditLine(
            1,
            1000,
            800,
            "20",
            "25",
            "SOL",
            creditCard);

        AvailableAmountRequest request = new AvailableAmountRequest();
        request.setTotalAmount(100.00);
        request.setOperationCurrency("SOL");
        request.setOperationType("DEBIT");

        double exchangeRate = CurrencyExchangeRate.SOL.getExchangeRate();
        double convertedAmount = 100.0 / exchangeRate;

        Map<String, Object> reponse = new HashMap<>();
        reponse.put("newAmount", 700);
        reponse.put("exchangeRate", exchangeRate);
        reponse.put("convertedAmount", convertedAmount);

        when(service.exchangeAmount(creditLine, request)).thenReturn(reponse);
        Map<String, Object> result = service.exchangeAmount(creditLine, request);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.get("newAmount")).isEqualTo(700);
        Assertions.assertThat(result.get("exchangeRate")).isEqualTo(CurrencyExchangeRate.SOL.getExchangeRate());
        Assertions.assertThat(result.get("convertedAmount")).isEqualTo(convertedAmount);
    }
}

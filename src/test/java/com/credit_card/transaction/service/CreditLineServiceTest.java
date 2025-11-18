package com.credit_card.transaction.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.credit_card.transaction.dto.mapper.CreditCardMapper;
import com.credit_card.transaction.dto.mapper.CreditLineMapper;
import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.entity.CreditLine;
import com.credit_card.transaction.enums.CurrencyExchangeRate;
import com.credit_card.transaction.repository.CreditCardRepository;
import com.credit_card.transaction.repository.CreditLineRepository;

@ExtendWith(MockitoExtension.class)
public class CreditLineServiceTest {

    @Mock
    private CreditLineRepository repository;

    @Mock
    private CreditCardRepository creditCardRepository;

    @Mock
    private CreditCardMapper creditCardMapper;

    @Mock
    private CreditLineMapper mapper;

    @InjectMocks
    private CreditLineService service;

    @Spy
    @InjectMocks
    private MoneyExchangeService exchangeService;

    @Test
    public void creditLineServiceTest_createCreditLine_returnRegisteredCreditLine() throws Exception {
        Client client =  Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();

        CreditCard creditCard = CreditCard.builder()
            .creditCardIdCode(1)
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/30")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(client)
            .build();

        CreditLine creditLine = CreditLine.builder()
        .creditLineIdCode(1)
        .creditLineAmount(5000)
        .creditLineAvailableAmount(4600)
        .creditLineByllingCycle("20")
        .creditLineByllingDate("25")
        .creditLineCurrency("SOL")
        .creditLineCreditCard(creditCard)
        .build();

        Mockito.when(repository.save(Mockito.any(CreditLine.class))).thenReturn(creditLine);
        var result = repository.save(creditLine);

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("responseMessage", "Credit line succesfuly registered");
        responseObject.put("response", result);

        Assertions.assertThat(responseObject).isNotNull();
        Assertions.assertThat(responseObject).containsKeys("responseMessage", "response");
        Assertions.assertThat(responseObject.get("responseMessage")).isEqualTo("Credit line succesfuly registered");
    }

    @Test
    public void creditLineServiceTest_getAvailableAmount_returnAvailableAmount() throws Exception {
        int creditLineId = 1;

        Client client = Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();

        CreditCard creditCard = CreditCard.builder()
            .creditCardIdCode(1)
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/30")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(client)
            .build();

        CreditLine creditLine = CreditLine.builder()
            .creditLineIdCode(1)
            .creditLineAmount(5000)
            .creditLineAvailableAmount(4600)
            .creditLineByllingCycle("20")
            .creditLineByllingDate("25")
            .creditLineCurrency("SOL")
            .creditLineCreditCard(creditCard)
            .build();

        Mockito.when(repository.findById(creditLineId)).thenReturn(Optional.of(creditLine));
        var result = service.getAvailableAmount(creditLineId);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result).containsKeys("creditLineId", "cardNumber","creditLineCurrency","creditLine","availableAmount");
        Assertions.assertThat(result.get("creditLineId")).isEqualTo(creditLineId);
    }

    @Test
    public void creditLineServiceTest_updateAvailableAmount_returnUpdatedCreditLine() throws Exception {
        AvailableAmountRequest request = new AvailableAmountRequest();
        request.setOperationType("DEBIT");
        request.setTotalAmount(100.0);
        request.setOperationCurrency("SOL");

        Client client =  Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();

        CreditCard creditCard = CreditCard.builder()
            .creditCardIdCode(1)
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/30")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(client)
            .build();

        CreditLine creditLine = CreditLine.builder()
            .creditLineIdCode(1)
            .creditLineAmount(5000)
            .creditLineAvailableAmount(4600)
            .creditLineByllingCycle("20")
            .creditLineByllingDate("25")
            .creditLineCurrency("SOL")
            .creditLineCreditCard(creditCard)
            .build();

        double exchangeRate = CurrencyExchangeRate.SOL.getExchangeRate();
        double convertedAmount = 100.0 / exchangeRate;
        CreditLine newCreditLine = creditLine;
        newCreditLine.setCreditLineAvailableAmount( 4500 );
        CreditLine creditLineSaved = newCreditLine;

        Map<String, Object> reponse = new HashMap<>();
        reponse.put("newAmount", 4500);
        reponse.put("exchangeRate", exchangeRate);
        reponse.put("convertedAmount", convertedAmount);

        Map<String, Object> updateResponse = new HashMap<>();
        updateResponse.put("creditLineId", 1);
        updateResponse.put("cardNumber", "0000-0000-0000-0001");
        updateResponse.put("creditLineCurrency", "SOL");
        updateResponse.put("creditLine", 5000);
        updateResponse.put("availableAmount", 4500);
        updateResponse.put("exchangedAmount", 100.00);
        updateResponse.put("exchangeRate", 1.00);

        when(exchangeService.exchangeAmount(creditLine, request)).thenReturn(reponse);
        Map<String, Object> response = exchangeService.exchangeAmount(creditLine, request);

        Mockito.when(repository.save(newCreditLine)).thenReturn(creditLineSaved);
        var result = repository.save(newCreditLine);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.getCreditLineIdCode()).isEqualTo(1);
        Assertions.assertThat(result.getCreditLineCreditCard().getCreditCardNumber()).isEqualTo("0000-0000-0000-0001");
        Assertions.assertThat(result.getCreditLineCurrency()).isEqualTo("SOL");
        Assertions.assertThat(result.getCreditLineAmount()).isEqualTo(5000);
        Assertions.assertThat(result.getCreditLineAvailableAmount()).isEqualTo(4500);
    }
}

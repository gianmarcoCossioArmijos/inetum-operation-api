package com.credit_card.transaction.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.lang.StackWalker.Option;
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
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.dto.response.CreditLineResponse;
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

    @Mock
    private MoneyExchangeService exchangeService;

    @Test
    public void creditLineServiceTest_createCreditLine_returnCreditLine() throws Exception {
        CreditCardRequest creditCardRequest= new CreditCardRequest(
                "0000-0000-0000-0001",
                "20/30",
                "001",
                true,
                1);

        CreditLineRequest request = new CreditLineRequest(
            5000,
            4600,
            "20",
            "25",
            "SOL",
            creditCardRequest);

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

        CreditCard creditCardResponse = CreditCard.builder()
            .creditCardIdCode(1)
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/30")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(client)
            .build();

        CreditLineResponse response = new CreditLineResponse(
            1,
            5000,
            4600,
            "20",
            "25",
            "SOL",
            1);

        Mockito.when(creditCardRepository.findByCreditCardNumber("0000-0000-0000-0001"))
            .thenReturn(Optional.empty());
        Mockito.when(creditCardMapper.toEntity(Mockito.any(CreditCardRequest.class)))
            .thenReturn(creditCard);
        Mockito.when(creditCardRepository.save(creditCard)).thenReturn(creditCardResponse);

        Mockito.when(repository.save(Mockito.any(CreditLine.class))).thenReturn(creditLine);
        Mockito.when(mapper.toResponse(creditLine)).thenReturn(response);
        var result = service.createCreditLine(request);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result).containsKeys("responseMessage", "response");
        Assertions.assertThat(result.get("responseMessage")).isEqualTo("Credit line succesfuly registered");
    }

    @Test
    public void creditLineService_createCreditLine_existingCreditCard_returnCreditLine() throws Exception {
        CreditCardRequest creditCardRequest= new CreditCardRequest(
                "0000-0000-0000-0001",
                "20/30",
                "001",
                true,
                1);

        CreditLineRequest request = new CreditLineRequest(
            5000,
            4600,
            "20",
            "25",
            "SOL",
            creditCardRequest);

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

        CreditLineResponse response = new CreditLineResponse(
            1,
            5000,
            4600,
            "20",
            "25",
            "SOL",
            1);

        Mockito.when(creditCardRepository.findByCreditCardNumber("0000-0000-0000-0001"))
            .thenReturn(Optional.of(creditCard));

        Mockito.when(repository.save(Mockito.any(CreditLine.class))).thenReturn(creditLine);
        Mockito.when(mapper.toResponse(creditLine)).thenReturn(response);
        var result = service.createCreditLine(request);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result).containsKeys("responseMessage", "response");
        Assertions.assertThat(result.get("responseMessage")).isEqualTo("Credit line succesfuly registered");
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
    public void creditLineServiceTest_findClient_notFoundException() throws Exception {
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
        int creditLineId = 1;
        AvailableAmountRequest request = new AvailableAmountRequest();
        request.setOperationType("DEBIT");
        request.setTotalAmount(100.00);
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
            .creditLineAmount(5000.00)
            .creditLineAvailableAmount(4600.00)
            .creditLineByllingCycle("20")
            .creditLineByllingDate("25")
            .creditLineCurrency("SOL")
            .creditLineCreditCard(creditCard)
            .build();

        Map<String, Object> exchangeResponse = new HashMap<>();
        exchangeResponse.put("newAmount", 4500.00);
        exchangeResponse.put("exchangeRate", CurrencyExchangeRate.SOL.getExchangeRate());
        exchangeResponse.put("convertedAmount",  100.00);

        Mockito.when(repository.findById(creditLineId)).thenReturn(Optional.of(creditLine));
        Mockito.when(exchangeService.exchangeAmount(creditLine, request)).thenReturn(exchangeResponse);
        Mockito.when(repository.save(Mockito.any(CreditLine.class))).thenAnswer(r -> r.getArgument(0));
        Map<String, Object> result = service.updateAvailableAmount(request, creditLineId);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.get("creditLineId")).isEqualTo(1);
        Assertions.assertThat(result.get("cardNumber")).isEqualTo("0000-0000-0000-0001");
        Assertions.assertThat(result.get("creditLineCurrency")).isEqualTo("SOL");
        Assertions.assertThat(result.get("creditLine")).isEqualTo(5000.00);
        Assertions.assertThat(result.get("availableAmount")).isEqualTo(4500.00);
        Assertions.assertThat(result.get("exchangedAmount")).isEqualTo(100.00);
        Assertions.assertThat(result.get("exchangeRate")).isEqualTo(1.00);
    }
}

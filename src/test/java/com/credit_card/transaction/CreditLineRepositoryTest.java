package com.credit_card.transaction;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.entity.CreditLine;
import com.credit_card.transaction.repository.ClientRepository;
import com.credit_card.transaction.repository.CreditCardRepository;
import com.credit_card.transaction.repository.CreditLineRepository;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class CreditLineRepositoryTest {

    @Autowired
    private CreditLineRepository repository;

    @Autowired
    private CreditCardRepository creditCardRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Test
    public void creditLineRepository_createCreditLine_returnRegisteredCreditLine() {

        Client client = Client.builder()
            .clientDocumentType("DNI")
            .clientDocumentNumber("70707070")
            .clientFirstName("jorge")
            .clientLastName("ramirez")
            .clientEmail("ramirez@email.com")
            .build();
        Client registeredClient = clientRepository.save(client);
        CreditCard creditCard = CreditCard.builder()
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/32")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(registeredClient)
            .build();
        CreditCard registeredCreditCard = creditCardRepository.save(creditCard);
        CreditLine creditLine = CreditLine.builder()
            .creditLineAmount(5000)
            .creditLineAvailableAmount(4600)
            .creditLineByllingCycle("20")
            .creditLineByllingDate("26")
            .creditLineCurrency("SOL")
            .creditLineCreditCard(registeredCreditCard)
            .build();
        CreditLine registeredcreditLine = repository.save(creditLine);

        Assertions.assertThat(registeredcreditLine).isNotNull();
        Assertions.assertThat(registeredcreditLine.getCreditLineIdCode()).isGreaterThan(0);
    }

    @Test
    public void creditLineRepository_getAvailableAmount_returnFoundCreditLineAvailableAmount() {

        Client client = Client.builder()
            .clientDocumentType("DNI")
            .clientDocumentNumber("70707070")
            .clientFirstName("jorge")
            .clientLastName("ramirez")
            .clientEmail("ramirez@email.com")
            .build();
        Client registeredClient = clientRepository.save(client);
        CreditCard creditCard = CreditCard.builder()
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/32")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(registeredClient)
            .build();
        CreditCard registeredCreditCard = creditCardRepository.save(creditCard);
        CreditLine creditLine = CreditLine.builder()
            .creditLineAmount(5000)
            .creditLineAvailableAmount(4600)
            .creditLineByllingCycle("20")
            .creditLineByllingDate("26")
            .creditLineCurrency("SOL")
            .creditLineCreditCard(registeredCreditCard)
            .build();
        CreditLine registeredcreditLine = repository.save(creditLine);

        var found = repository.findById(registeredcreditLine.getCreditLineIdCode());
        Assertions.assertThat(found.get()).isNotNull();
        Assertions.assertThat(found.get().getCreditLineAvailableAmount()).isGreaterThan(0);
    }
}

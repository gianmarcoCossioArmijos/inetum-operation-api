package com.credit_card.transaction;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.repository.ClientRepository;
import com.credit_card.transaction.repository.CreditCardRepository;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class CreditCardRepositoryTest {

    @Autowired
    private CreditCardRepository repository;

    @Autowired
    private ClientRepository clientRepository;

    @Test
    public void creditCardRepository_createCreditCard_returnRegisteredCreditLine() {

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
        CreditCard registered = repository.save(creditCard);

        Assertions.assertThat(registered).isNotNull();
        Assertions.assertThat(registered.getCreditCardIdCode()).isGreaterThan(0);
    }

    @Test
    public void creditCardRepository_findByCreditCardNumber_returnFoundCreditLine() {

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
        
        CreditCard registered = repository.save(creditCard);
        var found = repository.findByCreditCardNumber(registered.getCreditCardNumber());
        Assertions.assertThat(found.get()).isNotNull();
        Assertions.assertThat(found.get().getCreditCardIdCode()).isGreaterThan(0);
    }
}

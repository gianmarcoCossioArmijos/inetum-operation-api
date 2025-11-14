package com.credit_card.transaction;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.repository.ClientRepository;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class ClientRepositoryTest {

    @Autowired
    private ClientRepository repository;

    @Test
    public void clientRepository_createClient_returnRegisteredClient() {
        Client client = Client.builder()
            .clientDocumentType("DNI")
            .clientDocumentNumber("70707070")
            .clientFirstName("jorge")
            .clientLastName("ramirez")
            .clientEmail("ramirez@email.com")
            .build();
        Client registered = repository.save(client);
        Assertions.assertThat(registered).isNotNull();
        Assertions.assertThat(registered.getClientIdCode()).isGreaterThan(0);
    }
}

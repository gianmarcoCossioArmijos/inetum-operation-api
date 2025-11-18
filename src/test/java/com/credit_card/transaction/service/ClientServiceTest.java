package com.credit_card.transaction.service;

import java.util.Map;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.credit_card.transaction.dto.mapper.ClientMapper;
import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.repository.ClientRepository;

@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {

    @Mock
    private ClientRepository repository;

    @Mock
    private ClientMapper mapper;

    @InjectMocks
    private ClientService service;

    @Test
    public void clientServiceTest_createClient_returnRegisteredClient() {
        Client client = Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();
        
        Client clientResposne = Client.builder()
            .clientIdCode(1)
            .clientDocumentType("DNI")
            .clientDocumentNumber("74031909")
            .clientFirstName("gianmarco")
            .clientLastName("armijos")
            .clientEmail("armijos@email.com")
            .build();

        Mockito.when(repository.save(client)).thenReturn(clientResposne); 
        var result = repository.save(client);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.getClientIdCode()).isEqualTo(1);
        Assertions.assertThat(result.getClientDocumentType()).isEqualTo("DNI");
        Assertions.assertThat(result.getClientDocumentNumber()).isEqualTo("74031909");
        Assertions.assertThat(result.getClientFirstName()).isEqualTo("gianmarco");
        Assertions.assertThat(result.getClientLastName()).isEqualTo("armijos");
        Assertions.assertThat(result.getClientEmail()).isEqualTo("armijos@email.com");
    }
}

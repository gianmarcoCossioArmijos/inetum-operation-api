package com.credit_card.transaction.mapper;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.credit_card.transaction.dto.mapper.ClientMapper;
import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.dto.response.ClientResponse;
import com.credit_card.transaction.entity.Client;

@SpringBootTest
public class ClientMappeTest {

    @Autowired
    private ClientMapper mapper;

    @Test
    void clientMapperTest_toEntity() {
		ClientRequest request = new ClientRequest(
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

		Client entity = mapper.toEntity(request);
        entity.setClientIdCode(1);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getClientIdCode()).isEqualTo(1);
		Assertions.assertThat(entity.getClientDocumentType()).isEqualTo(request.documentType());
        Assertions.assertThat(entity.getClientDocumentNumber()).isEqualTo(request.document());
        Assertions.assertThat(entity.getClientFirstName()).isEqualTo(request.firstName());
        Assertions.assertThat(entity.getClientLastName()).isEqualTo(request.lastName());
        Assertions.assertThat(entity.getClientEmail()).isEqualTo(request.email());
	}

    @Test
	void clientMapperTest_toResponse() {
		Client entity = new Client(
            1,
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

		ClientResponse response = mapper.toResponse(entity);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getClientIdCode()).isEqualTo(response.clientId());
		Assertions.assertThat(entity.getClientDocumentType()).isEqualTo(response.documentType());
        Assertions.assertThat(entity.getClientDocumentNumber()).isEqualTo(response.document());
        Assertions.assertThat(entity.getClientFirstName()).isEqualTo(response.firstName());
        Assertions.assertThat(entity.getClientLastName()).isEqualTo(response.lastName());
        Assertions.assertThat(entity.getClientEmail()).isEqualTo(response.email());
	}
}

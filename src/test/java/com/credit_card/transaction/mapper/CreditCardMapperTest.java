package com.credit_card.transaction.mapper;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.credit_card.transaction.dto.mapper.CreditCardMapper;
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.response.CreditCardResponse;
import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;

@SpringBootTest
public class CreditCardMapperTest {

    @Autowired
    private CreditCardMapper mapper;

    @Test
    void creditCardMapperTest_toEntity() {
		CreditCardRequest request = new CreditCardRequest(
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            1);

		CreditCard entity = mapper.toEntity(request);
        entity.setCreditCardIdCode(1);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getCreditCardIdCode()).isEqualTo(1);
		Assertions.assertThat(entity.getCreditCardNumber()).isEqualTo(request.cardNumber());
        Assertions.assertThat(entity.getCreditCardExpiration()).isEqualTo(request.expiration());
        Assertions.assertThat(entity.getCreditCardCvv()).isEqualTo(request.cvv());
        Assertions.assertThat(entity.getCreditCardStatus()).isEqualTo(request.status());
	}

    @Test
	void creditCardMapperTest_toResponse() {
        Client client = new Client(
            1,
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

		CreditCard entity = new CreditCard(
            1,
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            client);

		CreditCardResponse reponse = mapper.toResponse(entity);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getCreditCardIdCode()).isEqualTo(reponse.clientId());
		Assertions.assertThat(entity.getCreditCardNumber()).isEqualTo(reponse.cardNumber());
        Assertions.assertThat(entity.getCreditCardExpiration()).isEqualTo(reponse.expiration());
        Assertions.assertThat(entity.getCreditCardCvv()).isEqualTo(reponse.cvv());
        Assertions.assertThat(entity.getCreditCardStatus()).isEqualTo(reponse.status());
        Assertions.assertThat(entity.getCreditCardClient()).isEqualTo(client);
	}
}

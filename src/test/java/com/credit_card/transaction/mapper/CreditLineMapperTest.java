package com.credit_card.transaction.mapper;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.credit_card.transaction.dto.mapper.CreditLineMapper;
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.dto.response.CreditLineResponse;
import com.credit_card.transaction.entity.Client;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.entity.CreditLine;

@SpringBootTest
public class CreditLineMapperTest {

    @Autowired
    private CreditLineMapper mapper;

    @Test
    void creditLineMapperTest_toEntity() {
        CreditCardRequest creditCardRequest = new CreditCardRequest(
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            1);

		CreditLineRequest request = new CreditLineRequest(
            1000.00,
            800.00,
            "20",
            "25",
            "SOL",
            creditCardRequest);

        CreditCard creditCard = CreditCard.builder()
            .creditCardIdCode(1)
            .creditCardNumber("0000-0000-0000-0001")
            .creditCardExpiration("20/30")
            .creditCardCvv("001")
            .creditCardStatus(true)
            .creditCardClient(new Client(1,
                            "DNI",
                            "74031909",
                            "gianmarco",
                            "armijos",
                            "armijos@email")).build();

		CreditLine entity = mapper.toEntity(request);
        entity.setCreditLineIdCode(1);
        entity.setCreditLineCreditCard(creditCard);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getCreditLineIdCode()).isNotNull();
		Assertions.assertThat(entity.getCreditLineAmount()).isEqualTo(request.creditLine());
        Assertions.assertThat(entity.getCreditLineAvailableAmount()).isEqualTo(request.availableAmount());
        Assertions.assertThat(entity.getCreditLineByllingCycle()).isEqualTo(request.byllingCycle());
        Assertions.assertThat(entity.getCreditLineByllingDate()).isEqualTo(request.byllingDate());
        Assertions.assertThat(entity.getCreditLineCurrency()).isEqualTo(request.currency());
        Assertions.assertThat(entity.getCreditLineCreditCard()).isEqualTo(creditCard);
	}

    @Test
	void creditLineMapperTest_toResponse() {
        Client client = new Client(
            1,
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

		CreditCard creditCard = new CreditCard(
            1,
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            client);

        CreditLine entity = new CreditLine(
            1,
            1000.00,
            800.00,
            "20",
            "25",
            "SOL",
            creditCard);

		CreditLineResponse response = mapper.toResponse(entity);

        Assertions.assertThat(entity).isNotNull();
        Assertions.assertThat(entity.getCreditLineIdCode()).isEqualTo(response.creditLineId());
		Assertions.assertThat(entity.getCreditLineAmount()).isEqualTo(response.creditLine());
        Assertions.assertThat(entity.getCreditLineAvailableAmount()).isEqualTo(response.availableAmount());
        Assertions.assertThat(entity.getCreditLineByllingCycle()).isEqualTo(response.byllingCycle());
        Assertions.assertThat(entity.getCreditLineByllingDate()).isEqualTo(response.byllingDate());
        Assertions.assertThat(entity.getCreditLineCurrency()).isEqualTo(response.currency());
        Assertions.assertThat(entity.getCreditLineCreditCard()).isEqualTo(creditCard);
	}
}

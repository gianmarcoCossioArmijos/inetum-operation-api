package com.credit_card.transaction.dto.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.response.CreditCardResponse;
import com.credit_card.transaction.entity.CreditCard;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CreditCardMapper {

    @Mapping(target = "creditCardIdCode", ignore = true)
    @Mapping(source = "cardNumber", target = "creditCardNumber")
    @Mapping(source = "expiration", target = "creditCardExpiration")
    @Mapping(source = "cvv", target = "creditCardCvv")
    @Mapping(source = "status", target = "creditCardStatus")
    @Mapping(target = "creditCardClient", ignore = true)
    CreditCard toEntity(CreditCardRequest request);

    @Mapping(source = "creditCardIdCode", target = "creditCardId")
    @Mapping(source = "creditCardNumber", target = "cardNumber")
    @Mapping(source = "creditCardExpiration", target = "expiration")
    @Mapping(source = "creditCardCvv", target = "cvv")
    @Mapping(source = "creditCardStatus", target = "status")
    @Mapping(source = "creditCardClient.clientIdCode", target = "clientId")
    public CreditCardResponse toResponse(CreditCard creditCard);
}

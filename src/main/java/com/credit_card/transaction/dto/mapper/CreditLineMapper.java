package com.credit_card.transaction.dto.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.dto.response.CreditLineResponse;
import com.credit_card.transaction.entity.CreditLine;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CreditLineMapper {

    @Mapping(target = "creditLineIdCode", ignore = true)
    @Mapping(source = "creditLine", target = "creditLineAmount")
    @Mapping(source = "availableAmount", target = "creditLineAvailableAmount")
    @Mapping(source = "byllingCycle", target = "creditLineByllingCycle")
    @Mapping(source = "byllingDate", target = "creditLineByllingDate")
    @Mapping(source = "currency", target = "creditLineCurrency")
    @Mapping(target = "creditLineCreditCard", ignore = true)
    CreditLine toEntity(CreditLineRequest request);

    @Mapping(source = "creditLineIdCode", target = "creditLineId")
    @Mapping(source = "creditLineAmount", target = "creditLine")
    @Mapping(source = "creditLineAvailableAmount", target = "availableAmount")
    @Mapping(source = "creditLineByllingCycle", target = "byllingCycle")
    @Mapping(source = "creditLineByllingDate", target = "byllingDate")
    @Mapping(source = "creditLineCurrency", target = "currency")
    @Mapping(source = "creditLineCreditCard.creditCardIdCode", target = "creditCardId")
    CreditLineResponse toResponse(CreditLine creditLine);
}

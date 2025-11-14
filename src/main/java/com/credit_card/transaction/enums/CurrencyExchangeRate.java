package com.credit_card.transaction.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CurrencyExchangeRate {

    DOLLAR(3.35),
    EURO(4.21),
    SOL(1.0);

    private final Double exchangeRate;
}

package com.credit_card.transaction.exception;

public class CreditLineExceededAmountException extends RuntimeException {

    public CreditLineExceededAmountException(String message) {
        super(message);
    }
}

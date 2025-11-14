package com.credit_card.transaction.service;

import org.springframework.stereotype.Service;
import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.entity.CreditLine;
import com.credit_card.transaction.enums.CurrencyExchangeRate;
import com.credit_card.transaction.exception.CreditLineExceededAmountException;

@Service
public class MoneyExchangeService {

    public Double exchangeAmount(CreditLine creditLine, AvailableAmountRequest request) {
        // constants declaration
        final Double creditLineAmount = creditLine.getCreditLineAmount();
        final Double creditLineAvailableAmount = creditLine.getCreditLineAvailableAmount();
        final String creditLineCurrency = creditLine.getCreditLineCurrency();
        final Double operationAmount = request.getTotalAmount();
        final String operationCurrency = request.getOperationCurrency();
        final String operationType = request.getOperationType();
        Double newAmount;

        System.out.println("REQUEST AMOUNT:" + operationAmount);
        System.out.println("REQUEST CURRENCY:" + operationCurrency);
        System.out.println("REQUEST OPERATION:" + operationType);

        // credit line currency validation
        if (creditLineCurrency.equals("DOLLAR")) {

            // operation currency validation
            if (operationCurrency.equals("DOLLAR")) {
                newAmount = updateAmount(operationType, creditLineAmount, creditLineAvailableAmount, operationAmount);
                System.out.println("CONVERTED AMOUNT:" + newAmount);
            } else {
                Double convertedAmount = operationAmount / CurrencyExchangeRate.DOLLAR.getExchangeRate();
                newAmount = updateAmount(operationType, creditLineAmount, creditLineAvailableAmount, convertedAmount);

                System.out.println("CONVERTED AMOUNT:" + newAmount);
            }
        } else {

            // operation currency validation
            if (operationCurrency.equals("SOL")) {
                newAmount = updateAmount(operationType, creditLineAmount, creditLineAvailableAmount, operationAmount);
                System.out.println("CONVERTED AMOUNT:" + newAmount);
            } else {
                Double convertedAmount = operationAmount * CurrencyExchangeRate.DOLLAR.getExchangeRate();
                newAmount = updateAmount(operationType, creditLineAmount, creditLineAvailableAmount, convertedAmount);

                System.out.println("CONVERTED AMOUNT:" + newAmount);
            }
        }
        return newAmount;
    }

    public Double updateAmount(String operationType, Double creditLineAmount, Double creditLineAvailableAmount, Double operationAmount) {
        Double newAmount;
        System.out.println("CREDIT LINE AMOUNT:" + creditLineAmount);

        if (operationType.equals("DEBIT")) {
            newAmount = creditLineAvailableAmount - operationAmount;
            System.out.println("NEW AMOUNT DEBIT:" + newAmount);
        } else {
            newAmount = creditLineAvailableAmount + operationAmount ;
            System.out.println("NEW AMOUNT CREDIT:" + newAmount);
            if (newAmount > creditLineAmount) {
                throw new CreditLineExceededAmountException("The amount of debt payment after update exceeded credit line amount");
            }
        }
        return newAmount;
    }
}

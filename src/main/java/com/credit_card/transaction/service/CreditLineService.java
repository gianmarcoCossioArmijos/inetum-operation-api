package com.credit_card.transaction.service;

import java.util.HashMap;
import java.util.Map;

import com.credit_card.transaction.dto.request.CreditCardNumberRequest;
import org.springframework.stereotype.Service;
import com.credit_card.transaction.dto.mapper.CreditCardMapper;
import com.credit_card.transaction.dto.mapper.CreditLineMapper;
import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.entity.CreditCard;
import com.credit_card.transaction.entity.CreditLine;
import com.credit_card.transaction.exception.CreditLineNotFoundExceptionn;
import com.credit_card.transaction.repository.CreditCardRepository;
import com.credit_card.transaction.repository.CreditLineRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreditLineService {

    private final CreditCardRepository creditCardRepository;
    private final CreditLineRepository creditLineRepository;
    private final CreditCardMapper creditCardMapper;
    private final CreditLineMapper creditLineMapper;
    private final MoneyExchangeService exchangeService;

    public Map<String, Object> createCreditLine(CreditLineRequest request) {
        // validate existing credit card
        CreditCard creditCard = new CreditCard();
        var creditCardRegistered = creditCardRepository.findByCreditCardNumber(request.creditCard().cardNumber());
        if (creditCardRegistered.isEmpty()) {
            var entity = creditCardMapper.toEntity(request.creditCard());
            creditCard = creditCardRepository.save(entity);
        } else {
            creditCard = creditCardRegistered.get();
        }

        // credit line object setup
        CreditLine creditLine = new CreditLine();
        creditLine.setCreditLineAmount(request.creditLine());
        creditLine.setCreditLineAvailableAmount(request.availableAmount());
        creditLine.setCreditLineByllingCycle(request.byllingCycle());
        creditLine.setCreditLineByllingDate(request.byllingDate());
        creditLine.setCreditLineCurrency(request.currency());
        creditLine.setCreditLineCreditCard(creditCard);

        // credit line persistence
        var savedCreditLine = creditLineRepository.save(creditLine);
        var response = creditLineMapper.toResponse(savedCreditLine);

        // reponse object to return
        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("responseMessage", "Credit line succesfuly registered");
        responseObject.put("response", response);
        return responseObject;
    }

    public Map<String, Object> validateCardNumber(CreditCardNumberRequest request) {
        // get credit card
        var creditCard = creditCardRepository.findByCreditCardNumber(request.getCreditCardNumber())
            .orElseThrow(() -> new CreditLineNotFoundExceptionn(String.format("Credit Card %s not found", request.getCreditCardNumber())));

        // get credit line
        String creditLineCurrency = request.getCreditLineCurrency();
        int creditCardIdCode = creditCard.getCreditCardIdCode();
        var creditLine = creditLineRepository.findByCreditLineCreditCardIdAndCreditLineCurrency(creditCardIdCode, creditLineCurrency)
                .orElseThrow(() -> new CreditLineNotFoundExceptionn(String.format("Credit line with ID %s not found", creditCardIdCode)));

        // response validation and iteration
        int creditLineId = creditLine.get(0).getCreditLineIdCode();
        if (creditLine.size() > 1) {
            for (int i = 0; i < creditLine.size(); i++) {
                if (creditLine.get(i).getCreditLineCurrency().equals(creditLineCurrency) ) {
                    creditLineId =  creditLine.get(i).getCreditLineIdCode();
                }
            }
        }

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("creditCardIdCode", creditLineId);
        return responseObject;
    }

    public Map<String, Object> getAvailableAmount(int creditLineId) {
        // get credit line
        var creditLine = creditLineRepository.findById(creditLineId)
            .orElseThrow(() -> new CreditLineNotFoundExceptionn(String.format("Credit line with ID %s not found", creditLineId)));

        // reponse object to return
        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("creditLineId", creditLine.getCreditLineIdCode());
        responseObject.put("cardNumber", creditLine.getCreditLineCreditCard().getCreditCardNumber());
        responseObject.put("creditLineCurrency", creditLine.getCreditLineCurrency());
        responseObject.put("creditLine", creditLine.getCreditLineAmount());
        responseObject.put("availableAmount", creditLine.getCreditLineAvailableAmount());
        return responseObject;
    }

    public Map<String, Object> updateAvailableAmount(AvailableAmountRequest request, int creditLineId) {
        // find credit line and get exhange rate and
        //new credit line available amount from  exchange service
        CreditLine creditLine = creditLineRepository.findById(creditLineId)
            .orElseThrow(() -> new CreditLineNotFoundExceptionn(String.format("Credit line with ID %s not found", creditLineId)));
        var exchangeResponse = exchangeService.exchangeAmount(creditLine, request);

        // extract new amount, exhange rate and converted amount
        Double newAmount = (Double) exchangeResponse.get("newAmount");
        Double convertedAmount = (Double) exchangeResponse.get("convertedAmount");
        Double exchangeRate = (Double) exchangeResponse.get("exchangeRate");

        // update credit line new amount
        creditLine.setCreditLineAvailableAmount(newAmount);
        var response = creditLineRepository.save(creditLine);

        // reponse object to return
        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("creditLineId", response.getCreditLineIdCode());
        responseObject.put("cardNumber", response.getCreditLineCreditCard().getCreditCardNumber());
        responseObject.put("creditLineCurrency", creditLine.getCreditLineCurrency());
        responseObject.put("creditLine", response.getCreditLineAmount());
        responseObject.put("availableAmount", response.getCreditLineAvailableAmount());
        responseObject.put("exchangedAmount", convertedAmount);
        responseObject.put("exchangeRate", exchangeRate);
        return responseObject;
    }
}

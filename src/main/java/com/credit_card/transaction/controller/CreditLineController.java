package com.credit_card.transaction.controller;

import java.util.Map;

import com.credit_card.transaction.dto.request.CreditCardNumberRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.service.CreditLineService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/credit-line")
public class CreditLineController {

    private final CreditLineService service;

    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createCreditLine(@Valid @RequestBody CreditLineRequest request) {
        return ResponseEntity.ok(service.createCreditLine(request));
    }

    @GetMapping("/available-amount/{creditLineId}")
    public ResponseEntity<Map<String, Object>> getAvailableAmount(@Valid @PathVariable("creditLineId") int creditLineId) {
        return ResponseEntity.ok(service.getAvailableAmount(creditLineId));
    }

    @PostMapping("/validate-card")
    public ResponseEntity<Map<String, Object>> getAvailableAmount(@RequestBody CreditCardNumberRequest request) {
        return ResponseEntity.ok(service.validateCardNumber(request));
    }

    @PutMapping("/update-amount/{creditLineId}")
    public ResponseEntity<Map<String, Object>> updateAvailableAmount(
                                                @Valid @PathVariable("creditLineId") int creditLineId,
                                                @RequestBody AvailableAmountRequest request) {
        return ResponseEntity.ok(service.updateAvailableAmount(request, creditLineId));
    }
}

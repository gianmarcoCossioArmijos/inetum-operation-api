package com.credit_card.transaction.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.service.ClientService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/client")
public class ClientController {

    private final ClientService service;

    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createClient(@Valid @RequestBody ClientRequest request) {
        return ResponseEntity.ok(service.createClient(request));
    }
}

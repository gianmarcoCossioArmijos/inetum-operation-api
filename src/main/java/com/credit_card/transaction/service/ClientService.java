package com.credit_card.transaction.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.credit_card.transaction.dto.mapper.ClientMapper;
import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.repository.ClientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    public Map<String, Object> createClient(ClientRequest request) {
        var entity = mapper.toEntity(request);
        var response = mapper.toResponse(repository.save(entity));

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("responseMessage", "Client succesfuly registered");
        responseObject.put("response", response);
        return responseObject;
    }
}

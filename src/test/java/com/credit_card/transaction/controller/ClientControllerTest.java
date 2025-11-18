package com.credit_card.transaction.controller;

import static org.mockito.Mockito.times;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.credit_card.transaction.dto.request.ClientRequest;
import com.credit_card.transaction.dto.response.ClientResponse;
import com.credit_card.transaction.service.ClientService;

@WebMvcTest(ClientController.class)
public class ClientControllerTest {

    @MockitoBean
    private ClientService service;

    @Autowired
    private MockMvc mvc;

    @Test
    void clientController_createClient_registeredClient() throws Exception{
        ClientRequest request = new ClientRequest(
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

        ClientResponse response = new ClientResponse(
            1,
            "DNI",
            "74031909",
            "gianmarco",
            "armijos",
            "armijos@email.com");

        String json = """
            {
                "documentType": "DNI",
                "document": "74031909",
                "firstName": "gianmarco",
                "lastName": "armijos",
                "email": "armijos@email.com"
            }
            """;

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("responseMessage", "Client succesfuly registered");
        responseObject.put("response", response);

        Mockito.when(service.createClient(Mockito.any(ClientRequest.class))).thenReturn(responseObject);    
        mvc.perform(post("/api/v1/client/create").contentType(MediaType.APPLICATION_JSON).content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.responseMessage").value("Client succesfuly registered"))
            .andExpect(jsonPath("$.response.clientId").value(1));
        Mockito.verify(service, times(1)).createClient(request);
    }
}

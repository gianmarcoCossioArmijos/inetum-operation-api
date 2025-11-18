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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.credit_card.transaction.dto.request.AvailableAmountRequest;
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.dto.response.CreditLineResponse;
import com.credit_card.transaction.service.CreditLineService;

@WebMvcTest(CreditLineController.class)
public class CreditLineControllerTest {

    @MockitoBean
    private CreditLineService service;

    @Autowired
    private MockMvc mvc;

    @Test
    void creditLineController_createCreditLine_returnRegisteredCreditLine() throws Exception{
        CreditCardRequest creditCardRequest = new CreditCardRequest(
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            1);

        CreditLineRequest request = new CreditLineRequest(
            5000,
            4600,
            "20",
            "25",
            "SOL",
            creditCardRequest);

        CreditLineResponse response = new CreditLineResponse(
        1,
        5000,
        4600,
        "20",
        "25",
        "SOL",
        1);

        String json = """
            {
                "creditLine": 5000,
                "availableAmount": 4600,
                "byllingCycle": "20",
                "byllingDate": "25",
                "currency": "SOL",
                "creditCard": {
                    "cardNumber": "0000-0000-0000-0001",
                    "expiration": "20/30",
                    "cvv": "001",
                    "status": true,
                    "clientId": 1
                }
            }
            """;

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("responseMessage", "Credit line succesfuly registered");
        responseObject.put("response", response);

        Mockito.when(service.createCreditLine(Mockito.any(CreditLineRequest.class))).thenReturn(responseObject);    
        mvc.perform(post("/api/v1/credit-line/create").contentType(MediaType.APPLICATION_JSON).content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.responseMessage").value("Credit line succesfuly registered"))
            .andExpect(jsonPath("$.response.creditLineId").value(1));
        Mockito.verify(service, times(1)).createCreditLine(request);
    }

    @Test
    void creditLineController_getAvailableAmount_returnAvailableAmount() throws Exception{
        int creditLineId = 1;

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("creditLineId", 1);
        responseObject.put("cardNumber", "0000-0000-0000-0001");
        responseObject.put("creditLineCurrency", "SOL");
        responseObject.put("creditLine", 5000);
        responseObject.put("availableAmount", 4600);

        Mockito.when(service.getAvailableAmount(Mockito.anyInt())).thenReturn(responseObject);    
        mvc.perform(get("/api/v1/credit-line/available-amount/{creditLineId}", creditLineId).contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.creditLineId").value(1))
            .andExpect(jsonPath("$.cardNumber").value("0000-0000-0000-0001"))
            .andExpect(jsonPath("$.creditLineCurrency").value("SOL"))
            .andExpect(jsonPath("$.creditLine").value(5000))
            .andExpect(jsonPath("$.availableAmount").value(4600));
        Mockito.verify(service, times(1)).getAvailableAmount(creditLineId);
    }

    @Test
    void creditLineController_updateAvailableAmount_returnCreditLine() throws Exception{
        int creditLineId = 1;
        AvailableAmountRequest request = new AvailableAmountRequest(
            "DEBIT",
            20.00,
            "SOL");

        String json = """
            {
                "operationType": "DEBIT",
                "totalAmount": 20,
                "operationCurrency": "SOL"
            }
            """;

        Map<String, Object> responseObject = new HashMap<>();
        responseObject.put("creditLineId", 1);
        responseObject.put("cardNumber", "0000-0000-0000-0001");
        responseObject.put("creditLineCurrency", "SOL");
        responseObject.put("creditLine", 5000);
        responseObject.put("availableAmount", 4600);
        responseObject.put("exchangedAmount", 20.00);
        responseObject.put("exchangeRate", 1.00);

        Mockito.when(service.updateAvailableAmount(Mockito.any(AvailableAmountRequest.class), Mockito.anyInt())).thenReturn(responseObject);    
        mvc.perform(put("/api/v1/credit-line/update-amount/{creditLineId}", creditLineId).contentType(MediaType.APPLICATION_JSON)
            .content(json))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.creditLineId").value(1))
            .andExpect(jsonPath("$.cardNumber").value("0000-0000-0000-0001"))
            .andExpect(jsonPath("$.creditLineCurrency").value("SOL"))
            .andExpect(jsonPath("$.creditLine").value(5000))
            .andExpect(jsonPath("$.availableAmount").value(4600))
            .andExpect(jsonPath("$.exchangedAmount").value(20.00))
            .andExpect(jsonPath("$.exchangeRate").value(1.00));
        Mockito.verify(service, times(1)).updateAvailableAmount(request, creditLineId);
    }
}

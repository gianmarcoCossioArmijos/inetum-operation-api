package com.credit_card.transaction.advise;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.credit_card.transaction.advice.GlobalExceptionHandler;
import com.credit_card.transaction.controller.CreditLineController;
import com.credit_card.transaction.dto.request.CreditCardRequest;
import com.credit_card.transaction.dto.request.CreditLineRequest;
import com.credit_card.transaction.exception.CreditLineNotFoundExceptionn;
import com.credit_card.transaction.service.CreditLineService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = CreditLineController.class)
@Import(GlobalExceptionHandler.class)
public class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private CreditLineService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void creditLineNotFoundException() throws Exception {
        int creditLinId = 1;
        Mockito.when(service.getAvailableAmount(creditLinId)).thenThrow(new CreditLineNotFoundExceptionn("Credit line not found"));
        mvc.perform(get("/api/v1/credit-line/available-amount/{creditLineId}", creditLinId)
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Credit line not found"));
    }

    @Test
    void methodArgumentNotValidException() throws Exception {
        CreditCardRequest creditCardRequest = new CreditCardRequest(
            "0000-0000-0000-0001",
            "20/30",
            "001",
            true,
            1);

        CreditLineRequest request = new CreditLineRequest(
            5000,
            0,
            "20",
            "25",
            "SOL",
            creditCardRequest);

        mvc.perform(post("/api/v1/credit-line/create").contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void handleGeneralException() throws Exception {
        Mockito.when(service.createCreditLine(Mockito.any())).thenThrow(new RuntimeException("Random error"));
        mvc.perform(post("/api/v1/credit-line/created").contentType(MediaType.APPLICATION_JSON)
            .content("{}"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.message").value("An unexpected error occurred"));
    }
}

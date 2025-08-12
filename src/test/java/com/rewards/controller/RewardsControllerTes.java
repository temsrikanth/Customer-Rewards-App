package com.rewards.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rewards.Entity.TransactionEntity;
import com.rewards.service.RewardsService;

@WebMvcTest(RewardsController.class)
class RewardsControllerTes {

	@Autowired
    private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;

    @MockBean
    private RewardsService rewardsService;

    @Test
    void testPostThenGet() throws Exception {
        // Prepare test transaction data
        List<TransactionEntity> transactions = List.of(
            new TransactionEntity(null, "C001", 150, LocalDate.of(2025, 1, 10)),
            new TransactionEntity(null, "C001", 200, LocalDate.of(2025, 1, 15))
        );

        String postJson = objectMapper.writeValueAsString(transactions);

        // 1. POST transactions - expect 201 Created
        mockMvc.perform(post("/api/rewards/transactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(postJson))
                .andExpect(status().isCreated());

        // 2. GET rewards for customer - expect 200 OK
        com.rewards.model.RewardsResponse mockResponse = new com.rewards.model.RewardsResponse();
        mockResponse.setMonthlyPoints(Map.of("2025-01", 100));  // Example map with one entry

        // Mock the service method
        when(rewardsService.calculateRewards("C001")).thenReturn(mockResponse);
        mockMvc.perform(get("/api/rewards/C001")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
                // you can also add more assertions on response content here
    }

}

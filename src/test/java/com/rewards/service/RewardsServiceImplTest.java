package com.rewards.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.rewards.Entity.TransactionEntity;
import com.rewards.Repository.TransactionRepository;
import com.rewards.model.RewardsResponse;

class RewardsServiceImplTest {

	@Test
    void testCalculateRewards() {
        // Mock repository
        TransactionRepository repo = mock(TransactionRepository.class);
        RewardsServiceImpl service = new RewardsServiceImpl(repo);

        // Test data
        List<TransactionEntity> transactions = Arrays.asList(
                new TransactionEntity(null, "C001", 120, LocalDate.of(2025, 1, 10)),
                new TransactionEntity(null, "C001", 60, LocalDate.of(2025, 1, 12)));

        when(repo.findByCustomerId("C001")).thenReturn(transactions);

        // Call service
        RewardsResponse response = service.calculateRewards("C001");

        // Assertions
        assertEquals("C001", response.getCustomerId());
        assertEquals(90 + 10, response.getTotalPoints()); // 100 total points
        assertTrue(response.getMonthlyPoints().containsKey("JANUARY"));

        verify(repo, times(1)).findByCustomerId("C001");
    }

}

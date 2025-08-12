package com.rewards.Repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.rewards.Entity.TransactionEntity;

@DataJpaTest
class TransactionRepositoryTest {

	  @Autowired
	    private TransactionRepository repository;

	    @Test
	    void testSaveAndFindByCustomerId() {
	        // Save transaction
	    	TransactionEntity transaction = new TransactionEntity(null, "C002", 150, LocalDate.of(2025, 1, 15));
	        repository.save(transaction);

	        // Fetch transaction
	        List<TransactionEntity> result = repository.findByCustomerId("C002");

	        assertEquals(1, result.size());
	        assertEquals("C002", result.get(0).getCustomerId());
	        assertEquals(150, result.get(0).getAmount());
	        
	    }

}

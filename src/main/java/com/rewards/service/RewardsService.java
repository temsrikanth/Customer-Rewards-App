package com.rewards.service;

import com.rewards.Entity.*;
import com.rewards.model.RewardsResponse;
import java.util.*;

public interface RewardsService {
	
	List<TransactionEntity> saveTransactions(List<TransactionEntity> transactions);

    RewardsResponse calculateRewards(String customerId);

}

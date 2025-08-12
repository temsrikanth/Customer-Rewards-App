package com.rewards.service;

import com.rewards.Entity.TransactionEntity;
import com.rewards.model.RewardsResponse;
import com.rewards.Repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class RewardsServiceImpl implements RewardsService {
	
	private final TransactionRepository transactionRepository;

    public RewardsServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<TransactionEntity> saveTransactions(List<TransactionEntity> transactions) {
        return transactionRepository.saveAll(transactions);
    }

    @Override
    public RewardsResponse calculateRewards(String customerId) {
    	List<TransactionEntity> transactions = transactionRepository.findByCustomerId(customerId);
        Map<String, Integer> monthlyPoints = new HashMap<>();
        int total = 0;

        for (TransactionEntity tx : transactions) {
            if (!tx.getCustomerId().equals(customerId)) {
                continue;
            }
            int points = getPoints(tx.getAmount());
            String month = tx.getDate().getMonth().toString();
            monthlyPoints.put(month, monthlyPoints.getOrDefault(month, 0) + points);
            total += points;
        }

        RewardsResponse response = new RewardsResponse();
        response.setCustomerId(customerId);
        response.setMonthlyPoints(monthlyPoints);
        response.setTotalPoints(total);
        return response;
    }

    private int getPoints(double amount) {
        int points = 0;
        if (amount > 100) {
            points += (int) ((amount - 100) * 2);
            points += 50;
        } else if (amount > 50) {
            points += (int) (amount - 50);
        }
        return points;
    }
}

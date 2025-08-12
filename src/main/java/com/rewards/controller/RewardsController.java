package com.rewards.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rewards.Entity.TransactionEntity;
import com.rewards.model.RewardsResponse;
import com.rewards.service.RewardsService;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@CrossOrigin(origins = "*")
public class RewardsController {

    @Autowired
    private  RewardsService rewardsService;

    @PostMapping("/transactions")
    public ResponseEntity<List<TransactionEntity>> addTransactions(@RequestBody List<TransactionEntity> transactions) {
        try {
            if (transactions == null || transactions.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            List<TransactionEntity> saved = rewardsService.saveTransactions(transactions);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<RewardsResponse> getRewards(@PathVariable String customerId) {
        try {
            RewardsResponse rewards = rewardsService.calculateRewards(customerId);
            if (rewards == null || rewards.getMonthlyPoints() == null  || rewards.getMonthlyPoints().isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(rewards);
        } catch (Exception e) {
        	e.printStackTrace(); 
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

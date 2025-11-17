package com.authshield.AuthShield.service;

import lombok.RequiredArgsConstructor;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import com.authshield.AuthShield.model.Transaction;
import com.authshield.AuthShield.repository.TransactionRepository;
import com.authshield.AuthShield.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository repo;
    private final UserRepository userRepo;

    public Transaction createTransaction(String username, Transaction t) {
        User user = (User) userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        t.setUser((com.authshield.AuthShield.model.User) user);
        t.setStatus(t.getAmount() > 10000 ? "SUSPICIOUS" : "APPROVED");
        return repo.save(t);
    }
public List<Transaction> getUserTransactions(String username) {
    User user = (User) userRepo.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
    return repo.findByUser(user);
}
}

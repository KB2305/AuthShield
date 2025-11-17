package com.authshield.AuthShield.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.authshield.AuthShield.model.Transaction;
import com.authshield.AuthShield.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService service;

    @PostMapping("/pay")
    public ResponseEntity<Transaction> makePayment(@AuthenticationPrincipal UserDetails user,
                                                   @RequestBody Transaction tx) {
        return ResponseEntity.ok(service.createTransaction(user.getUsername(), tx));
    }

    @GetMapping("/history")
    public ResponseEntity<List<Transaction>> getHistory(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(service.getUserTransactions(user.getUsername()));
    }
}

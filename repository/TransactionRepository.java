package com.authshield.AuthShield.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.authshield.AuthShield.model.Transaction;
import com.authshield.AuthShield.model.User;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUser(org.apache.catalina.User user);
}

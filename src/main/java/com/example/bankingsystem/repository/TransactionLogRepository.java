package com.example.bankingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionLogRepository extends JpaRepository<TransactionLogRepository, Long> {
}

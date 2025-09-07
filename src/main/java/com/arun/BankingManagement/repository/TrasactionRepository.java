package com.arun.BankingManagement.repository;

import com.arun.BankingManagement.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrasactionRepository extends JpaRepository<Transaction,Long> {
}

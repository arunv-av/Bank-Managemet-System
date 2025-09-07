package com.arun.BankingManagement.repository;

import com.arun.BankingManagement.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}

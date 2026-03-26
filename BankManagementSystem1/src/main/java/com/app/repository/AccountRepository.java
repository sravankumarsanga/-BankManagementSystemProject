package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.entity.Accounts;

public interface AccountRepository extends JpaRepository<Accounts, Integer> {

    @Query("SELECT a FROM Accounts a WHERE a.accountNumber = :accountNumber")
    Accounts findByAccountNumber(@Param("accountNumber") String accountNumber);
}

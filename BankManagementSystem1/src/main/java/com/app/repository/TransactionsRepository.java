package com.app.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import com.app.entity.Transactions;

public interface TransactionsRepository extends JpaRepository<Transactions, Integer> {

    @Query("SELECT t FROM Transactions t WHERE t.accounts.accountNumber = :accountNumber")
    List<Transactions> findByAccountNumber(@Param("accountNumber") String accountNumber);

}

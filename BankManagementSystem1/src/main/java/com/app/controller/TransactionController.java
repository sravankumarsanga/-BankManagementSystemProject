package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.entity.Transactions;
import com.app.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // ✅ Deposit
    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(
            @RequestParam String accountNumber,
            @RequestParam double amount) {

        return ResponseEntity.ok(
                service.depositMoney(accountNumber, amount));
    }

    // ✅ Withdraw
    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(
            @RequestParam String accountNumber,
            @RequestParam double amount) {

        return ResponseEntity.ok(
                service.withdrawMoney(accountNumber, amount));
    }

    // ✅ Transfer
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam String senderAccountNumber,
            @RequestParam String receiverAccountNumber,
            @RequestParam double amount) {

        return ResponseEntity.ok(
                service.transferMoney(senderAccountNumber,
                        receiverAccountNumber, amount));
    }
    // ✅ Transaction History
    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<Transactions>> getTransactionHistory(
            @PathVariable String accountNumber) {
        return ResponseEntity.ok(
                service.transactionHistoryByAccount(accountNumber));
    }
}
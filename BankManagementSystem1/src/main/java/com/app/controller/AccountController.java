package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Accounts;
import com.app.service.AccountsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountsService service;

    public AccountController(AccountsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Accounts> openAccount(@Valid @RequestBody Accounts account) {
        return ResponseEntity.ok(service.openAccount(account));
    }

    @GetMapping
    public ResponseEntity<List<Accounts>> getAllAccounts() {
        return ResponseEntity.ok(service.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Accounts> getAccountById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findByAccountId(id));
    }

    @GetMapping("/balance/{accountNumber}")
    public ResponseEntity<Double> getBalance(@PathVariable String accountNumber) {
        return ResponseEntity.ok(service.getAccountBalance(accountNumber));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Integer id) {
        service.deleteByAccountId(id);
        return ResponseEntity.ok("Delete operation completed");
    }
}
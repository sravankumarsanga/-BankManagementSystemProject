package com.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.entity.Accounts;
import com.app.exception.AccountNotFoundException;
import com.app.exception.InvalidAccountException;
import com.app.exception.InvalidAccountNumberException;
import com.app.repository.AccountRepository;

@Service
public class AccountsService {

    private final AccountRepository repo;

    public AccountsService(AccountRepository repo) {
        this.repo = repo;
    }

    public Accounts openAccount(Accounts accounts) {

        if (accounts.getAccountNumber() == null ||
            !accounts.getAccountNumber().matches("^BMS100\\d{4}$")) {
            throw new InvalidAccountNumberException("Invalid Account Number Format");
        }

        if (accounts.getAccountBalance() < 500) {
            throw new InvalidAccountException("Minimum balance is 500");
        }

        return repo.save(accounts);
    }

    public List<Accounts> getAllAccounts() {
        return repo.findAll();
    }

    public Accounts findByAccountId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }


    public void deleteByAccountId(Integer id) {
    	if (!repo.existsById(id)) {
    	    throw new AccountNotFoundException("Account not found");
    	}
    	repo.deleteById(id);
    }

    public double getAccountBalance(String accountNumber) {

        Accounts acc = repo.findByAccountNumber(accountNumber);

        if (acc == null) {
            throw new AccountNotFoundException("Account not found");
        }

        return acc.getAccountBalance();
    }
}

package com.app.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.app.entity.Accounts;
import com.app.entity.Transactions;
import com.app.exception.AccountNotFoundException;
import com.app.exception.InsufficientBalanceException;
import com.app.exception.InvalidAccountNumberException;
import com.app.repository.AccountRepository;
import com.app.repository.TransactionsRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TransactionService{
	
	private final  TransactionsRepository repo;
	private  AccountRepository accorepo;

	public TransactionService(TransactionsRepository repo, AccountRepository accorepo) {
		super();
		this.repo = repo;
		this.accorepo = accorepo;
	}
	@Transactional
	public String depositMoney(String accountNumber,double amount)throws AccountNotFoundException, InvalidAccountNumberException {
	    if (amount <= 0) {
	        throw new IllegalArgumentException("Amount must be greater than zero!");
	    }
	    if (accountNumber == null || accountNumber.length() < 10) {
	        throw new InvalidAccountNumberException("Invalid account number length");
	    }
	   
	    validateAccountNumber(accountNumber);

	    // Find account
	    Accounts account = accorepo.findByAccountNumber(accountNumber);

	    if (account == null) {
	         throw  new AccountNotFoundException("Account is not Found !");
	    }

	    // Update balance
	    double newBalance = account.getAccountBalance() + amount;
	    account.setAccountBalance(newBalance);

	    // Save updated account
	    accorepo.save(account);

	    // Save transaction record (optional but recommended)
	    Transactions tx = new Transactions();
	    tx.setAccounts(account);
	    tx.setType("DEPOSIT");
	    tx.setAmount(amount);
	    repo.save(tx);
	    return "balance is : " + newBalance + " Deposit Amount is " + amount;
	}
  
	@Transactional
	public String withdrawMoney(String accountNumber,double amount) throws AccountNotFoundException, InsufficientBalanceException, InvalidAccountNumberException
	{
		if (amount <= 0) {
		    throw new IllegalArgumentException("Amount must be greater than zero!");
		}
		if (accountNumber == null || accountNumber.length() < 10) {
		    throw new InvalidAccountNumberException("Invalid account number length");
		}
		validateAccountNumber(accountNumber);
		Accounts account = accorepo.findByAccountNumber(accountNumber);
		if (account == null) {
		    throw new AccountNotFoundException("Account not found!");
		}
		if (account.getAccountBalance() < amount) {
		    throw new InsufficientBalanceException("Insufficient balance!");
		}


		double newBalance = account.getAccountBalance()-amount;
		account.setAccountBalance(newBalance);
	    accorepo.save(account);

	    // Save transaction record (optional but recommended)
	    Transactions tx = new Transactions();
	    tx.setAccounts(account);
	    tx.setType("WITHDRAW");
	    tx.setAmount(amount);
	    repo.save(tx);
	     return  "balance is : " + newBalance + " Withdraw Amount is " + amount;
	    }
	
	@Transactional
	public String transferMoney(String senderAccountNumber,String receiverAccountNumber ,double amount) throws AccountNotFoundException, InsufficientBalanceException, InvalidAccountNumberException {
	  
	    if (amount <= 0) {
	        throw new IllegalArgumentException("Transfer amount must be greater than zero!");
	    }
	    if (senderAccountNumber == null || senderAccountNumber.length() < 10) {
	        throw new InvalidAccountNumberException("Invalid account number length");
	    }
	    if (receiverAccountNumber == null || receiverAccountNumber.length() < 10) {
	        throw new InvalidAccountNumberException("Invalid account number length");
	    }
		validateAccountNumber(senderAccountNumber);
		validateAccountNumber(receiverAccountNumber);
	    Accounts senderAccount = accorepo.findByAccountNumber(senderAccountNumber);
	    if (senderAccount == null) {
	        throw new AccountNotFoundException("Sender account not found!");
	    }

	    Accounts receiverAccount = accorepo.findByAccountNumber(receiverAccountNumber);
	    if (receiverAccount == null) {
	        throw new AccountNotFoundException("Receiver account not found!");
	    }

	    if (senderAccount.getAccountBalance() < amount) {
	        throw new InsufficientBalanceException("Insufficient balance in sender account!");
	    }

	    // Debit sender
	    senderAccount.setAccountBalance(senderAccount.getAccountBalance() - amount);
	    // Credit receiver
	    receiverAccount.setAccountBalance(receiverAccount.getAccountBalance() + amount);

	    accorepo.save(senderAccount);
	    accorepo.save(receiverAccount);

	    // Sender transaction
	    Transactions senderTx = new Transactions();
	    senderTx.setAccounts(senderAccount);
	    senderTx.setType("TRANSFER_OUT");
	    senderTx.setAmount(amount);
	    repo.save(senderTx);

	    // Receiver transaction
	    Transactions receiverTx = new Transactions();
	    receiverTx.setAccounts(receiverAccount);
	    receiverTx.setType("TRANSFER_IN");
	    receiverTx.setAmount(amount);
	    repo.save(receiverTx);
	    return "Transfer successful! Sender Balance: "
        + senderAccount.getAccountBalance()
        + ", Receiver Balance: "
        + receiverAccount.getAccountBalance();
	}

	public List<Transactions> transactionHistoryByAccount(String accountNumber)
	        throws InvalidAccountNumberException, AccountNotFoundException {

	    if (accountNumber == null || accountNumber.length() < 10) {
	        throw new InvalidAccountNumberException("Invalid account number length");
	    }

	    validateAccountNumber(accountNumber);

	    // optional but recommended → check account exists
	    Accounts account = accorepo.findByAccountNumber(accountNumber);
	    if (account == null) {
	        throw new AccountNotFoundException("Account not found!");
	    }

	    List<Transactions> listOfTransactions =
	            repo.findByAccountNumber(accountNumber);

	    if (listOfTransactions.isEmpty()) {
	        throw new RuntimeException(
	                "No transactions found for account: " + accountNumber);
	    }
	    return listOfTransactions;
	}
	private void validateAccountNumber(String accountNumber) {
	    if (accountNumber == null || !accountNumber.matches("^BMS100\\d{4}$")) {
	        throw new InvalidAccountNumberException("Invalid Account Number Format");
	    }
	}


	
}

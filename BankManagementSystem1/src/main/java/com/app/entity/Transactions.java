package com.app.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "transactions")
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionsId;

    @Positive(message = "Amount must be greater than zero")
    private double amount;

    @NotBlank(message = "Transaction type is required")
    @Pattern(regexp = "DEPOSIT|WITHDRAW|TRANSFER_IN|TRANSFER_OUT",
             message = "Transaction type must be CREDIT or DEBIT")
    private String type;

    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "accountId", nullable = false)
    @NotNull(message = "Account is required")
    @JsonBackReference
    private Accounts accounts;

   public Accounts getAccounts() {
		return accounts;
	}

	public void setAccounts(Accounts accounts) {
		this.accounts = accounts;
	}

	public Transactions() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Transactions(int transactionsId, double amount, String type, LocalDateTime dateTime) {
		super();
		this.transactionsId = transactionsId;
		this.amount = amount;
		this.type = type;
		this.dateTime = dateTime;
	}

	public int getTransactionsId() {
		return transactionsId;
	}
	public void setTransactionsId(int transactionsId) {
		this.transactionsId = transactionsId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public LocalDateTime getDateTime() {
		return dateTime;
	}
	@PrePersist
	public void setDateTime() {
	    this.dateTime = LocalDateTime.now();
	}

	@Override
	public String toString() {
		return "Transactions [transactionsId=" + transactionsId + ", amount=" + amount + ", type=" + type
				+ ", dateTime=" + dateTime + "]";
	}


	
}

package com.app.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;


@Entity
@Table(name = "accounts")
public class Accounts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountId;

    @NotBlank(message = "Account number is required")
    @Pattern(regexp = "^BMS100\\d{4}$", message = "Account number must be 9–18 digits")
    private String accountNumber;

    @PositiveOrZero(message = "Balance cannot be negative")
    private double accountBalance;

    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "SAVINGS|CURRENT|FIXED",
             message = "Account type must be SAVINGS, CURRENT, or FIXED")
    private String accountType;

    @ManyToOne
    @JoinColumn(name = "customerId", nullable = false)
    @NotNull(message = "Customer is required")
    @JsonBackReference
    private Customer customer;

    @OneToMany(mappedBy = "accounts", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Transactions> transactions;

	public String getAccountType() {
		return accountType;
	}
	public Customer getCustomer() {
		return customer;
	}
	public List<Transactions> getTransactions() {
		return transactions;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public void setTransactions(List<Transactions> transactions) {
		this.transactions = transactions;
	}
	public Accounts() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getAccountId() {
		return accountId;
	}
	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}
	
	@Override
	public String toString() {
		return "Accounts [accountId=" + accountId + ", accountNumber=" + accountNumber + ", accountBalance="
				+ accountBalance + ", accountType=" + accountType + "]";
	}
	
  
}

package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Accounts;
import com.app.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>
{
	@Query("SELECT c.accounts FROM Customer c WHERE c.customerId = :id")
	List<Accounts> findAccountsByCustomerId(int id);

}

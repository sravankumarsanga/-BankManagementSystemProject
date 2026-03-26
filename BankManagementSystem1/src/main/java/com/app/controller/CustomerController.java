package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.entity.Accounts;
import com.app.entity.Customer;
import com.app.service.CustomerServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerServices service;

    public CustomerController(CustomerServices service) {
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
        return ResponseEntity.ok(service.createCustomer(customer));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomer() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    // ✅ GET BY ID
    @GetMapping("/{customerId}")
    public ResponseEntity<Customer> getCustomer(@PathVariable int customerId) {
        return ResponseEntity.ok(service.getCustomerById(customerId));
    }

    // ✅ UPDATE
    @PutMapping("/{customerId}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable int customerId,
            @Valid @RequestBody Customer customer) {
        return ResponseEntity.ok(service.updateCustomer(customerId, customer));
    }

    // ✅ DELETE
    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> deleteCustomer(@PathVariable int customerId) {
        return ResponseEntity.ok(service.deleteCustomer(customerId));
    }

    // ✅ GET ACCOUNTS BY CUSTOMER ID
    @GetMapping("/{customerId}/accounts")
    public ResponseEntity<List<Accounts>> getAccountslist(@PathVariable int customerId) {
        return ResponseEntity.ok(service.getAccountsByCustomerId(customerId));
    }
}
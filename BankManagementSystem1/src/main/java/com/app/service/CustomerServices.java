package com.app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.app.entity.Accounts;
import com.app.entity.Customer;
import com.app.exception.CustomerNotFoundException;
import com.app.repository.CustomerRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerServices {

    private final CustomerRepository repo;

    public CustomerServices(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer createCustomer(Customer customer) {
        return repo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Customer getCustomerById(int customerId) {

        return repo.findById(customerId)
        	       .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));    }

    public Customer updateCustomer(int customerId, Customer updatedCustomer) {

        Customer cust = getCustomerById(customerId);

        cust.setCustomerName(updatedCustomer.getCustomerName());
        cust.setCustomerEmail(updatedCustomer.getCustomerEmail());
        cust.setCustomerPhone(updatedCustomer.getCustomerPhone());

        return repo.save(cust);
    }

    public String deleteCustomer(int customerId) {
        if (!repo.existsById(customerId)) {
            throw new CustomerNotFoundException("Customer not found with id: " + customerId);
        }

        repo.deleteById(customerId);
        return "Customer deleted successfully";
    }
    public List<Accounts> getAccountsByCustomerId(int customerId) {

        if (!repo.existsById(customerId)) {
            throw new CustomerNotFoundException("Customer not found with id:"+customerId);
        }
        return repo.findAccountsByCustomerId(customerId);
    }
}

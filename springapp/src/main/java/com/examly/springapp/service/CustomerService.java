package com.examly.springapp.service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepo repo;

    public CustomerService(CustomerRepo repo) {
        this.repo = repo;
    }

    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return repo.findById(id);
    }

    public Optional<Customer> updateCustomer(Long id, Customer customer) {
        return repo.findById(id).map(existing -> {
            customer.setCustomerId(id);
            return repo.save(customer);
        });
    }

    public Optional<Customer> getCustomerByEmail(String email) {
        return repo.findByEmail(email);
    }

    public List<Customer> getCustomersByCreditScore(Double score) {
        return repo.findByCreditScoreGreaterThanEqual(score);
    }
}

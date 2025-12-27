package com.examly.springapp.controller;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepo customerRepo;

    


    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody(required = false) Customer customer) {
        if (customer == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(customerRepo.save(customer));
    }
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerRepo.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customerRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer updatedCustomer) {

        return customerRepo.findById(id)
                .map(existing -> {
                    updatedCustomer.setCustomerId(id);
                    return ResponseEntity.ok(customerRepo.save(updatedCustomer));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (!customerRepo.existsById(id)) return ResponseEntity.notFound().build();
        customerRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Customer>> getCustomersPage(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("customerId").ascending());
        return ResponseEntity.ok(customerRepo.findAll(pageable));
    }
    @GetMapping("/email/{email}")
public ResponseEntity<String> getCustomerByEmail(@PathVariable String email) {

    return customerRepo.findByEmail(email)
            .map(customer -> ResponseEntity.ok(customer.toString()))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer not found with email: " + email));
}

   



    @GetMapping("/creditScore/{score}")
public ResponseEntity<?> getCustomersByCreditScore(@PathVariable Double score) {

    List<Customer> customers =
            customerRepo.findByCreditScoreGreaterThanEqual(score);

    if (customers.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No customers found with credit score >= " + score);
    }

    return ResponseEntity.ok(customers);
}


}

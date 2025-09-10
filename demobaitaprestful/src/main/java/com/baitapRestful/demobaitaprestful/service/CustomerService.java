package com.baitapRestful.demobaitaprestful.service;

import com.baitapRestful.demobaitaprestful.entity.Customer;
import com.baitapRestful.demobaitaprestful.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    // Constructor injection
    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(int id) {
        return repository.findById(id);
    }

    public void addCustomer(Customer customer) {
        repository.save(customer);
    }
}

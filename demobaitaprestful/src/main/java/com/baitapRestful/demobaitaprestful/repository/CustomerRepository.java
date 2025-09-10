package com.baitapRestful.demobaitaprestful.repository;

import com.baitapRestful.demobaitaprestful.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerRepository() {
        customers.add(new Customer(1, "Alice", "0123456789"));
        customers.add(new Customer(2, "Bob", "0987654321"));
    }

    public List<Customer> findAll() {
        return customers;
    }

    public Customer findById(int id) {
        return customers.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void save(Customer customer) {
        customers.add(customer);
    }
}

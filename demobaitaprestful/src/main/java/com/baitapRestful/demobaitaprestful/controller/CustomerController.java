package com.baitapRestful.demobaitaprestful.controller;

import com.baitapRestful.demobaitaprestful.entity.Customer;
import com.baitapRestful.demobaitaprestful.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAll() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable int id) {
        return service.getCustomerById(id);
    }

    @PostMapping
    public String add(@RequestBody Customer customer) {
        service.addCustomer(customer);
        return "Customer added successfully!";
    }
}

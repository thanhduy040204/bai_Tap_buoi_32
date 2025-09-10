package com.baitapRestful.demobaitaprestful.entity;

import java.util.List;

public class Order {
    private int id;
    private String customerName;
    private List<OrderItem> items;

    public Order() {}

    public Order(int id, String customerName, List<OrderItem> items) {
        this.id = id;
        this.customerName = customerName;
        this.items = items;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}

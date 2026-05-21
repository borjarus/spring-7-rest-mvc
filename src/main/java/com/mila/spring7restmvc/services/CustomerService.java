package com.mila.spring7restmvc.services;

import com.mila.spring7restmvc.model.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(UUID uuid);

    Customer saveNewCustomer(Customer customer);
}

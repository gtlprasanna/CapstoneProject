package com.claimsProcessingSystem.service;

import java.util.List;

import com.claimsProcessingSystem.entity.User;

public interface CustomerService {

    List<User> getAllCustomers();

    User getCustomerById(Long id);

    void deleteCustomer(Long id);

}
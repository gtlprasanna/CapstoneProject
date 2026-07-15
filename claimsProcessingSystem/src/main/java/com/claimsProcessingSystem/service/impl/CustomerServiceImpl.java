
package com.claimsProcessingSystem.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.claimsProcessingSystem.entity.User;
import com.claimsProcessingSystem.enums.Role;
import com.claimsProcessingSystem.exception.ResourceNotFoundException;
import com.claimsProcessingSystem.repository.UserRepository;
import com.claimsProcessingSystem.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAllCustomers() {

        return userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.CUSTOMER)
                .collect(Collectors.toList());
    }

    @Override
    public User getCustomerById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("Customer Not Found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new ResourceNotFoundException("Customer Not Found");
        }

        return user;
    }

    @Override
    public void deleteCustomer(Long id) {

        User user = getCustomerById(id);

        userRepository.delete(user);
    }
}
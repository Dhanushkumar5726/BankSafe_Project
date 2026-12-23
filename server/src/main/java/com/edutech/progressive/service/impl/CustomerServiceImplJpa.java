package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;
import java.util.Collections;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.service.CustomerService;

@Service
public class CustomerServiceImplJpa implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImplJpa(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customers> getAllCustomers() throws SQLException {
        return customerRepository.findAll();
    }

    public Customers getCustomerById(int customerId) throws SQLException {
        return customerRepository.findByCustomerId(customerId);
    }

    public int addCustomer(Customers customers) throws SQLException {
        Customers savedCustomer = customerRepository.save(customers);
        return savedCustomer.getCustomerId();
    }

    public void updateCustomer(Customers customers) throws SQLException {
        customerRepository.save(customers);
    }

    @Transactional
    public void deleteCustomer(int customerId) throws SQLException {
        customerRepository.deleteByCustomerId(customerId);
    }

    public List<Customers> getAllCustomersSortedByName() throws SQLException {
        List<Customers> customers = customerRepository.findAll();
        Collections.sort(customers);
        return customers;
    }
}
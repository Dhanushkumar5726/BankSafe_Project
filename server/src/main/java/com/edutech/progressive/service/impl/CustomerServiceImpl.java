package com.edutech.progressive.service.impl;
import com.edutech.progressive.dao.*;
import com.edutech.progressive.entity.*;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;

import java.util.List;

import javax.transaction.Transactional;

import java.util.ArrayList;
import java.sql.*;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.repository.TransactionRepository;
public class CustomerServiceImpl {
    private CustomerDAO customerDAO;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;
    private static List<Customers> customersList = new ArrayList<>();
    public CustomerServiceImpl(CustomerRepository customerRepository,AccountRepository accountRepository,TransactionRepository transactionRepository){
        this.customerRepository=customerRepository;
        this.accountRepository=accountRepository;
        this.transactionRepository=transactionRepository;
    }
    public List<Customers> getAllCustomers() throws SQLException{
        customersList = customerDAO.getAllCustomers();
        return customersList;
    }
    public int addCustomer(Customers customers)throws SQLException{
        Customers existing =
        customerRepository.findByEmail(customers.getEmail());
        if (existing != null) {
        throw new CustomerAlreadyExistsException("Customer already exists");
    }
        return customerDAO.addCustomer(customers);
    }
    public List<Customers> getAllCustomersSortedByName() throws SQLException {
        customersList=customerDAO.getAllCustomers();
        customersList.sort((c1,c2) -> c1.getName().compareTo(c2.getName()));
        return customersList;
    }
    public void updateCustomer(Customers customers)throws SQLException {
        Customers existing =
        customerRepository.findByEmail(customers.getEmail());

if (existing != null &&
    existing.getCustomerId() != customers.getCustomerId()) {

    throw new CustomerAlreadyExistsException(
        "Email already registered"
    );
}
        customerDAO.updateCustomer(customers);

    }
    @Transactional
public void deleteCustomer(int customerId) throws SQLException {

    transactionRepository.deleteByCustomerId(customerId);

    accountRepository.deleteAccountsByCustomerId(customerId);

    customerRepository.deleteByCustomerId(customerId);
}
    public Customers getCustomerById(int customerId) throws SQLException {
        return customerDAO.getCustomerById(customerId);
    }


}
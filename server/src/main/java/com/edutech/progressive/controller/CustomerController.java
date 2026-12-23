package com.edutech.progressive.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.service.CustomerService;
import com.edutech.progressive.service.impl.CustomerServiceImplArraylist;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    private CustomerServiceImplArraylist arraylistService =
            new CustomerServiceImplArraylist();

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers()
            throws SQLException {

        return ResponseEntity.ok(
                customerService.getAllCustomers());
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customers> getCustomerById(
            @PathVariable int customerId) throws SQLException {

        Customers customer =
                customerService.getCustomerById(customerId);

        if (customer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(customer);
    }

    @PostMapping
    public ResponseEntity<Integer> addCustomer(
            @RequestBody Customers customers) throws SQLException {

        int customerId = customerService.addCustomer(customers);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerId);
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable int customerId,
            @RequestBody Customers customers) throws SQLException {

        customers.setCustomerId(customerId);
        customerService.updateCustomer(customers);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable int customerId) throws SQLException {

        customerService.deleteCustomer(customerId);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Customers>> getAllCustomersFromArrayList() {

        return ResponseEntity.ok(
                arraylistService.getAllCustomers());
    }

    @GetMapping("/fromArrayList/all")
    public ResponseEntity<List<Customers>>
            getAllCustomersSortedByNameFromArrayList() {

        return ResponseEntity.ok(
                arraylistService.getAllCustomersSortedByName());
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addCustomersToArrayList(
            @RequestBody Customers customers) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(arraylistService.addCustomer(customers));
    }

    public ResponseEntity<List<Transactions>>
            getAllTransactionsByCustomerId(int customerId) {

        return null;
    }
}
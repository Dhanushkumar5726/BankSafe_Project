package com.edutech.progressive.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.service.impl.TransactionServiceImplJpa;
import com.edutech.progressive.service.TransactionService;
import com.edutech.progressive.service.impl.AccountServiceImplJpa;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionServiceImplJpa transactionServiceImplJpa;
    private final AccountServiceImplJpa accountServiceImplJpa;
    public TransactionController(TransactionServiceImplJpa transactionServiceImplJpa,AccountServiceImplJpa accountServiceImplJpa) {
        this.transactionServiceImplJpa = transactionServiceImplJpa;
        this.accountServiceImplJpa = accountServiceImplJpa;
    }
    @GetMapping
    public List<Transactions> getAllTransactions() throws SQLException {
        return transactionServiceImplJpa.getAllTransactions();
    }
    @GetMapping("/{transactionId}")
    public Transactions getTransactionById(@PathVariable int transactionId) throws SQLException {
        return transactionServiceImplJpa.getTransactionById(transactionId);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int addTransaction(@RequestBody Transactions transaction) throws SQLException {
        return transactionServiceImplJpa.addTransaction(transaction);
    }
    @PutMapping("/{transactionId}")
    public void updateTransaction(@PathVariable int transactionId,@RequestBody Transactions transaction) throws SQLException {
        transaction.setTransactionId(transactionId);
        transactionServiceImplJpa.updateTransaction(transaction);
    }
    @DeleteMapping("/{transactionId}")
    public void deleteTransaction(@PathVariable int transactionId) throws SQLException {
        transactionServiceImplJpa.deleteTransaction(transactionId);
    }
    @GetMapping("/user/{customerId}")
    public List<Transactions> getAllTransactionsByCustomerId( @PathVariable int customerId) throws SQLException {
        return transactionServiceImplJpa.getTransactionsByCustomerId(customerId);
    }
}
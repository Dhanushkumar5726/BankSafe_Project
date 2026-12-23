package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.exception.OutOfBalanceException;
import com.edutech.progressive.exception.WithdrawalLimitException;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.TransactionService;

@Service
public class TransactionServiceImplJpa implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImplJpa(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public List<Transactions> getAllTransactions()
            throws SQLException {

        return transactionRepository.findAll();
    }
    @Override
public Transactions getTransactionById(int transactionId)
        throws SQLException {

    System.out.println("REQUESTED ID: " + transactionId);

    List<Transactions> all = transactionRepository.findAll();

    System.out.println("TOTAL TRANSACTIONS: " + all.size());

    for (Transactions t : all) {
        System.out.println(
            "DB ID: " + t.getTransactionId()
            + " AMOUNT: " + t.getAmount()
        );
    }

    Transactions result =
            transactionRepository.findByTransactionId(transactionId);

    System.out.println("QUERY RESULT: " + result);

    return result;
}@Override
@Transactional
public int addTransaction(Transactions transaction)
        throws SQLException {

    double amount = transaction.getAmount();
    String type = transaction.getTransactionType();

    // Step 1: Check withdrawal limit
    if ("DEBIT".equalsIgnoreCase(type) && amount > 30000) {
        throw new WithdrawalLimitException(
            "Withdrawal limit exceeded"
        );
    }

    // Step 2: Find and validate account
    Accounts suppliedAccount = transaction.getAccounts();

    int accountId = transaction.getAccountId();

    if (suppliedAccount != null) {
        accountId = suppliedAccount.getAccountId();
    }

    final int lookupId = accountId;

    Accounts account = accountRepository.findById(lookupId)
        .orElseThrow(() -> new AccountNotFoundException(
            "Account not found with ID: " + lookupId
        ));

    // Step 3: Validate and update balance
    if ("DEBIT".equalsIgnoreCase(type)) {

        if (amount > account.getBalance()) {
            throw new OutOfBalanceException(
                "Insufficient account balance"
            );
        }

        account.setBalance(account.getBalance() - amount);

    } else if ("CREDIT".equalsIgnoreCase(type)) {

        account.setBalance(account.getBalance() + amount);

    } else {
        throw new IllegalArgumentException(
            "Invalid transaction type"
        );
    }

    // Step 4: Save
    accountRepository.save(account);

    Transactions saved = transactionRepository.save(transaction);

    return saved.getTransactionId();
}
    @Override
    public void updateTransaction(Transactions transaction)
            throws SQLException {

        transactionRepository.save(transaction);
    }

    @Override
    public void deleteTransaction(int transactionId)
            throws SQLException {

        transactionRepository.deleteById(transactionId);
    }
    @Override
public List<Transactions> getTransactionsByCustomerId(int customerId)
        throws SQLException {

    List<Accounts> accounts =
        accountRepository.getAccountsByCustomerCustomerId(customerId);

    if (accounts == null || accounts.isEmpty()) {
        throw new AccountNotFoundException(
            "No account found for customer ID: " + customerId
        );
    }

    List<Transactions> result = new ArrayList<>();

    for (Accounts account : accounts) {
        result.addAll(
            transactionRepository.findByAccountsAccountId(
                account.getAccountId()
            )
        );
    }

    return result;
}
}
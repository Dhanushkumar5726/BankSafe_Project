package com.edutech.progressive.service.impl;
import com.edutech.progressive.entity.*;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.exception.OutOfBalanceException;
import com.edutech.progressive.dao.*;
import java.sql.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.AccountService;

import org.springframework.transaction.annotation.Transactional;
public class AccountServiceImpl  implements AccountService{
    private AccountDAO accountDAO;
    private static List<Accounts> accountsList = new ArrayList<>();
    private final TransactionRepository transactionRepository;
    private  final AccountRepository accountRepository;
    public AccountServiceImpl(AccountRepository accountRepository,TransactionRepository transactionRepository){
        this.accountRepository=accountRepository;
        this.transactionRepository=transactionRepository;
    }
    public List<Accounts> getAllAccounts() throws SQLException{
        return accountDAO.getAllAccounts();
    }
    public int addAccount(Accounts accounts)throws SQLException{
        return accountDAO.addAccount(accounts);
    }
    public List<Accounts> getAllAccountsSortedByBalance() throws SQLException{
        List<Accounts> accountsList =   accountDAO.getAllAccounts();
        Collections.sort(accountsList);
        return accountsList;

    }
    public List<Accounts> getAccountByUser(int userId)throws SQLException{
        return accountsList;
    }
    @Override
public Accounts getAccountById(int accountId) throws SQLException {

    Accounts account = accountRepository.findById(accountId)
            .orElse(null);

    if (account == null) {
        throw new AccountNotFoundException(
            "Account not found with ID: " + accountId
        );
    }
    return account;
}
    public void updateAccount(Accounts accounts)throws SQLException{
         accountDAO.updateAccount(accounts);

    }
    public void deleteAccount(int accountId)throws SQLException{
            transactionRepository.deleteByAccountId(accountId);
            accountRepository.deleteById(accountId);
    }

}
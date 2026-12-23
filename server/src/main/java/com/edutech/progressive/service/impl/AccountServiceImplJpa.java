package com.edutech.progressive.service.impl;
 
import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.service.AccountService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
 
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
 
@Service
public class AccountServiceImplJpa implements AccountService {
 
    private final AccountRepository accountRepository;
 
    @Autowired
    public AccountServiceImplJpa(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
 
    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountRepository.findAll();
    }
 
@Override
public List<Accounts> getAccountsByUser(int customerId)throws SQLException {
    return accountRepository.getAccountsByCustomerCustomerId(customerId);
}
@Override
public Accounts getAccountById(int accountId) throws SQLException {
    System.out.println("accountId"+accountId);
    return accountRepository.findById(accountId).orElseThrow(()-> new AccountNotFoundException("Not found"));
}
   @Override
    public int addAccount(Accounts accounts) throws SQLException {
        Accounts savedAccount = accountRepository.save(accounts);
        return savedAccount.getAccountId();
    }
 
    @Override
    public void updateAccount(Accounts accounts) throws SQLException {
        accountRepository.save(accounts);
    }
 
    @Override
    public void deleteAccount(int accountId) throws SQLException {
        Accounts account = accountRepository.findById(accountId).orElseThrow(()-> new AccountNotFoundException("Not Found"));
        accountRepository.deleteById(accountId);
    }

    @Override
public List<Accounts> getAllAccountsSortedByBalance()
        throws SQLException {

    return accountRepository.findAll(
            Sort.by(Sort.Direction.ASC, "balance")
    );
}
}
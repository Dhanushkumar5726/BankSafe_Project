package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Transactions;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions, Integer> {
    Transactions findByTransactionId(int transactionId);
    @Query("SELECT t FROM Transactions t WHERE t.account.accountId = :accountId")
    List<Transactions> findByAccountsAccountId(@Param("accountId") int accountId);
    @Modifying
    @Transactional
    @Query("DELETE FROM Transactions t WHERE t.accountId = :accountId")
    void deleteByAccountId(@Param("accountId") int accountId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Transactions t WHERE t.accountId IN "+ "(SELECT a.accountId FROM Accounts a "+ "WHERE a.customer.customerId = :customerId)")
    void deleteByCustomerId(@Param("customerId") int customerId);

}
package com.edutech.progressive.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edutech.progressive.entity.*;;
public interface CustomerRepository extends JpaRepository<Customers, Integer> {
        Customers findByCustomerId(int customerId);
        public void deleteByCustomerId(int customerId);
        Customers findByEmail(String email);
        
        
}
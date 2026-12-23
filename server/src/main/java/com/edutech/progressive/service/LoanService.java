package com.edutech.progressive.service;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Loan;
import com.edutech.progressive.repository.LoanRepository;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepository.findById(id).orElse(null);
    }

    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    public void updateLoan(Loan loan) {

        Loan existingLoan = loanRepository.findById(loan.getId())
                .orElseThrow(() ->
                        new RuntimeException("Loan not found"));

        existingLoan.setLoanType(loan.getLoanType());
        existingLoan.setAmount(loan.getAmount());
        existingLoan.setDuration(loan.getDuration());

        loanRepository.save(existingLoan);
    }

    public void deleteLoan(Long id) {

        if (!loanRepository.existsById(id)) {
            throw new RuntimeException("Loan not found");
        }

        loanRepository.deleteById(id);
    }
}
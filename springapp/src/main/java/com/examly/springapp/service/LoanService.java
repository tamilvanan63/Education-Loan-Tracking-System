package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {

    private final LoanRepo repo;

    public LoanService(LoanRepo repo) {
        this.repo = repo;
    }

    public Loan addLoan(Loan loan) {
        return repo.save(loan);
    }

    public List<Loan> getAllLoans() {
        return repo.findAll();
    }

    public Loan getLoanById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Loan updateLoan(Long id, Loan loan) {
        Loan existing = repo.findById(id).orElseThrow();
        existing.setLoanAmount(loan.getLoanAmount());
        existing.setInterestRate(loan.getInterestRate());
        existing.setTenureMonths(loan.getTenureMonths());
        existing.setStatus(loan.getStatus());
        existing.setCustomer(loan.getCustomer());
        existing.setLoanType(loan.getLoanType());
        return repo.save(existing);
    }
}
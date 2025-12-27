package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanTypeService {

    private final LoanTypeRepo repo;

    public LoanTypeService(LoanTypeRepo repo) {
        this.repo = repo;
    }

    public LoanType addLoanType(LoanType loanType) {
        return repo.save(loanType);
    }

    public List<LoanType> getAllLoanTypes() {
        return repo.findAll();
    }

    public LoanType updateLoanType(Long id, LoanType loanType) {
        LoanType existing = repo.findById(id).orElseThrow();
        existing.setTypeName(loanType.getTypeName());
        existing.setDescription(loanType.getDescription());
        existing.setInterestRate(loanType.getInterestRate());
        return repo.save(existing);
    }
}

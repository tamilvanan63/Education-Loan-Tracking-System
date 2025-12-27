package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.service.LoanTypeService;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {

    private final LoanTypeService service;

    public LoanTypeController(LoanTypeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanType addLoanType(@RequestBody LoanType loanType) {
        return service.addLoanType(loanType);
    }

    @GetMapping
    public List<LoanType> getAllLoanTypes() {
        return service.getAllLoanTypes();
    }

    @PutMapping("/{id}")
    public LoanType updateLoanType(@PathVariable Long id,
                                   @RequestBody LoanType loanType) {
        return service.updateLoanType(id, loanType);
    }
}

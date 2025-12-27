package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Guarantor {
    @Id
    private Long guarantorId;
    private String guarantorName;
    private String email;
    private String phoneNumber;

    @ManyToOne
    private Loan loan;

    public Guarantor() {}

    // Getters and Setters
}




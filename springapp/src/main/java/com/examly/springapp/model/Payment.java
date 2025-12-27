package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Payment {
    @Id
    private Long paymentId;
    private Double amount;
    private Date paymentDate;

    @ManyToOne
    private Loan loan;

    public Payment() {}

  
}




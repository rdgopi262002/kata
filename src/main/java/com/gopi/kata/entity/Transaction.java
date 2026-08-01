package com.gopi.kata.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Getter @Setter
public class Transaction {
    private UUID id;
    private String account;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String description;

}

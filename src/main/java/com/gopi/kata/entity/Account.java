package com.gopi.kata.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;

@Entity @Getter @Setter
public class Account {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;
    private String accountNumber;
    private BigDecimal balance;
}

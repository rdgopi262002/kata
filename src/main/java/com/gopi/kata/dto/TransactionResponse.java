package com.gopi.kata.dto;

import com.gopi.kata.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        TransactionType type,
        BigDecimal amount,
        LocalDateTime timestamp,
        String description
) {}
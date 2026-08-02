package com.gopi.kata.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;


@Getter
@Setter
@Component
public class AccountResponse {
    private UUID accountId;
    private BigDecimal balance;
}

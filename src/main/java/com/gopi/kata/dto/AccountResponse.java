package com.gopi.kata.dto;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UUID;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Getter
@Setter
@Component
public class AccountResponse {
    private
    UUID accountId;
    private BigDecimal balance;
}

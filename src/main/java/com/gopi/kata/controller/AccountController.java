package com.gopi.kata.controller;

import com.gopi.kata.dto.AccountResponse;

import com.gopi.kata.service.AccountService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<AccountResponse> createAccount(){
        AccountResponse accResponse=accountService.createAccount();
        return ResponseEntity.status(CREATED).body(accResponse);

    }

    @PostMapping("/{accountId}/deposit")
    public AccountResponse deposit(@PathVariable UUID accountId,
                                   @RequestParam BigDecimal amount) {

        return accountService.deposit(accountId, amount);
    }

    @PostMapping("/{accountId}/withdraw")
    public AccountResponse withdraw(@PathVariable UUID accountId,
                                    @RequestParam BigDecimal amount) {

        return accountService.withdraw(accountId, amount);
    }
}

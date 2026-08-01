package com.gopi.kata.controller;

import com.gopi.kata.dto.AccountResponse;

import com.gopi.kata.service.AccountService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}

package com.gopi.kata.controller;


import com.gopi.kata.dto.TransactionResponse;
import com.gopi.kata.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/{accountId}")
    public List<TransactionResponse> getTransactionHistory(
            @PathVariable UUID accountId) {

        return transactionService.getTransactionHistory(accountId);
    }
}
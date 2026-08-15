package com.gopi.kata.service;

import com.gopi.kata.dto.AccountResponse;
import com.gopi.kata.entity.Account;
import com.gopi.kata.exception.AccountNotFoundException;
import com.gopi.kata.exception.InsufficientBalanceException;
import com.gopi.kata.exception.InvalidAmountException;
import com.gopi.kata.mapper.AccountMapper;
import com.gopi.kata.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Random;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final TransactionService transactionService;
    private static final Random RANDOM = new Random();


    @Transactional
    public AccountResponse createAccount() {
        Account account = new Account();

        String accountNumber;

        do {
            accountNumber = "AC-IOB-" + (100000 + RANDOM.nextInt(900000));
        } while (accountRepository.existsByAccountNumber(accountNumber));

            account.setAccountNumber(accountNumber);
            account.setBalance(BigDecimal.valueOf(1000));
            Account saved=accountRepository.save(account);

            return accountMapper.toDTO(saved);


    }

    @Transactional
    public AccountResponse deposit(UUID accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        account.setBalance(account.getBalance().add(amount));

        Account saved = accountRepository.save(account);

        transactionService.recordDeposit(
                saved,
                amount,
                "Deposit"
        );

        return accountMapper.toDTO(saved);
    }


    @Transactional
    public AccountResponse withdraw(UUID accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));


        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be positive");
        }


        if(account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }


        account.setBalance(account.getBalance().subtract(amount));

        Account saved = accountRepository.save(account);


        transactionService.recordWithdrawal(
                saved,
                amount,
                "Withdrawal"
        );


        return accountMapper.toDTO(saved);
    }

}

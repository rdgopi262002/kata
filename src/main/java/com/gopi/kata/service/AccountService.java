package com.gopi.kata.service;

import com.gopi.kata.dto.AccountResponse;
import com.gopi.kata.entity.Account;
import com.gopi.kata.mapper.AccountMapper;
import com.gopi.kata.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Random;


@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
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

}

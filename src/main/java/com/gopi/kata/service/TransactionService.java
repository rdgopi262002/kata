package com.gopi.kata.service;

import com.gopi.kata.dto.TransactionResponse;
import com.gopi.kata.entity.Account;
import com.gopi.kata.entity.Transaction;
import com.gopi.kata.entity.TransactionType;
import com.gopi.kata.mapper.TransactionMapper;
import com.gopi.kata.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;


    @Transactional
    public void recordDeposit(Account account, BigDecimal amount, String description) {

        saveTransaction(account, TransactionType.DEPOSIT, amount, description);
    }



    @Transactional
    public void recordWithdrawal(Account account, BigDecimal amount, String description) {

        saveTransaction(account,
                TransactionType.WITHDRAWAL, amount, description
        );
    }


    @Transactional
    public void recordTransferOut(Account account, BigDecimal amount, String description) {

        saveTransaction(account, TransactionType.TRANSFER_OUT, amount, description
        );
    }


    @Transactional
    public void recordTransferIn(Account account, BigDecimal amount, String description) {

        saveTransaction(account, TransactionType.TRANSFER_IN, amount, description);
    }


    private void saveTransaction(Account account,
                                 TransactionType type,
                                 BigDecimal amount,
                                 String description) {

        Transaction transaction = new Transaction();

        transaction.setAccount(account);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);
    }


    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionHistory(UUID accountId) {

        List<Transaction> transactions =
                transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);

        return transactionMapper.toDTO(transactions);
    }


}

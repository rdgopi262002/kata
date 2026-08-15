package com.gopi.kata.mapper;

import com.gopi.kata.dto.TransactionResponse;
import com.gopi.kata.entity.Transaction;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    TransactionResponse toDTO(Transaction transaction);

    List<TransactionResponse> toDTO(List<Transaction> transactions);
}
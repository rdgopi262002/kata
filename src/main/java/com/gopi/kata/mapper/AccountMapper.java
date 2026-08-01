package com.gopi.kata.mapper;

import com.gopi.kata.dto.AccountResponse;
import com.gopi.kata.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    public AccountResponse toDTO(Account account){
        AccountResponse accountResponse=new AccountResponse();
        accountResponse.setAccountId(account.getId());
        accountResponse.setBalance(account.getBalance());
        return accountResponse;

    }

}

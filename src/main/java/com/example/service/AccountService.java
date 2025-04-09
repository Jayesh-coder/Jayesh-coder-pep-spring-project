package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
@Service
public class AccountService {
    AccountRepository accountRepository;
    @Autowired
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account){
        if(findByUsername(account.getUsername()) != null) return null;
        return accountRepository.save(account);
    }

    public Account authenticateAccount(Account account){
        Account existingAccount = findByUsername(account.getUsername());
        if(existingAccount != null && 
           existingAccount.getPassword().equals(account.getPassword())) {
            return existingAccount;
        }
        return null;
    }

    private Account findByUsername(String username){
       return accountRepository.findAll().stream().filter(acc -> acc.getUsername().equals(username)).findFirst().orElse(null);
    }
}

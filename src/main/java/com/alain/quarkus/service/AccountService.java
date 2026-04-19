package com.alain.quarkus.service;

import com.alain.quarkus.model.Account;
import com.alain.quarkus.model.User;
import com.alain.quarkus.repository.AccountRepository;
import com.alain.quarkus.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class AccountService {

    @Inject
    AccountRepository accountRepository;

    @Inject
    UserRepository userRepository;

    @Transactional
    public Account createAccount(Long userId){

        User user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Account account = new Account();
        account.iban = "IT" + System.currentTimeMillis();
        account.balance = BigDecimal.ZERO;

        account.user = user;
        user.accounts.add(account);

        accountRepository.persist(account);

        return account;
    }

    public List<Account> getAccountsByUser(Long userId){
        return accountRepository.findByUserId(userId);
    }
}
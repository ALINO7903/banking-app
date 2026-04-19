package com.alain.quarkus.repository;

import com.alain.quarkus.model.Account;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class AccountRepository implements PanacheRepository<Account> {

    public List<Account> findByUserId(Long userId) {
        return find("user.id", userId).list();
    }

    public List<Account> findWhereBalanceMoreThan(BigDecimal balance){
        return find("balance > ?1", balance).list();
    }
}
package com.jose.digitalbanking.service;

import com.jose.digitalbanking.domain.Account;
import com.jose.digitalbanking.exception.InvalidBalanceException;
import com.jose.digitalbanking.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    // Injecao de dependencia pelo Construtor
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    // Método para criar conta
    public Account createAccount(String ownerName, BigDecimal initialBalance){

        // Regra de negócio: saldo inicial nao pode ser negativo
        if (initialBalance.compareTo(BigDecimal.ZERO) < 0){
            throw new InvalidBalanceException("Initial balance cannot be negative");
        }

        Account account = new Account(ownerName, initialBalance);

        return accountRepository.save(account);
    }

    // FUTURO: métodos como DEPOSIT, WITHDRAW, getAccount, listAccounts
}

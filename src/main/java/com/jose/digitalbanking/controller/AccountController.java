package com.jose.digitalbanking.controller;

import com.jose.digitalbanking.domain.Account;
import com.jose.digitalbanking.dto.AccountRequest;
import com.jose.digitalbanking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody AccountRequest request){
        Account account = accountService.createAccount(request.getOwnerName(), request.getInitialBalance());
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }
}

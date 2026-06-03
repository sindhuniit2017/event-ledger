package com.eventledger.accountservice.controller;

import com.eventledger.accountservice.dto.TransactionRequest;
import com.eventledger.accountservice.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    @PostMapping("/{accountId}/transactions")
    public String applyTransaction(
            @PathVariable String accountId,
            @RequestBody TransactionRequest request) {

        service.applyTransaction(request);

        return "Transaction Applied";
    }

    @GetMapping("/{accountId}/balance")
    public BigDecimal getBalance(
            @PathVariable String accountId) {

        return service.getBalance(accountId);
    }
}
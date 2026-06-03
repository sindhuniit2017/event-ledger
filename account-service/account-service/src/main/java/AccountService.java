package com.eventledger.accountservice.service;

import com.eventledger.accountservice.dto.TransactionRequest;
import com.eventledger.accountservice.entity.AccountTransaction;
import com.eventledger.accountservice.repository.AccountTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountTransactionRepository repository;

    public void applyTransaction(TransactionRequest request) {

        if (repository.findByEventId(request.getEventId()).isPresent()) {
            return;
        }

        AccountTransaction tx =
                AccountTransaction.builder()
                        .eventId(request.getEventId())
                        .accountId(request.getAccountId())
                        .type(request.getType())
                        .amount(request.getAmount())
                        .eventTimestamp(request.getEventTimestamp())
                        .build();

        repository.save(tx);
    }

    public BigDecimal getBalance(String accountId) {

        List<AccountTransaction> txs =
                repository.findByAccountId(accountId);

        BigDecimal balance = BigDecimal.ZERO;

        for (AccountTransaction tx : txs) {

            if ("CREDIT".equals(tx.getType())) {
                balance = balance.add(tx.getAmount());
            } else {
                balance = balance.subtract(tx.getAmount());
            }
        }

        return balance;
    }
}
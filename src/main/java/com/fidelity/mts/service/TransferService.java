package com.fidelity.mts.service;

import com.fidelity.mts.dto.TransferRequest;
import com.fidelity.mts.dto.TransferResponse;
import com.fidelity.mts.entity.Account;
import com.fidelity.mts.entity.TransactionLog;
import com.fidelity.mts.enums.TransactionStatus;
import com.fidelity.mts.exceptions.*;
import com.fidelity.mts.repository.AccountRepository;
import com.fidelity.mts.repository.TransactionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class TransferService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Transactional
    public TransferResponse transfer(TransferRequest request) {
        // Idempotency Check
        if (transactionLogRepository.findByIdempotencyKey(request.getIdempotencyKey()).isPresent()) {
            throw new DuplicateTransferException("Duplicate transfer");
        }

        Account fromAccount = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        Account toAccount = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        validateTransfer(fromAccount, toAccount, request);

        // Execute Transfer
        fromAccount.debit(request.getAmount());
        toAccount.credit(request.getAmount());

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        // Log Transaction
        TransactionLog log = new TransactionLog();
        log.setFromAccountId(fromAccount.getId());
        log.setToAccountId(toAccount.getId());
        log.setAmount(request.getAmount());
        log.setStatus(TransactionStatus.SUCCESS);
        log.setIdempotencyKey(request.getIdempotencyKey());
        transactionLogRepository.save(log);

        TransferResponse response = new TransferResponse();
        response.setTransactionId(log.getId());
        response.setStatus("SUCCESS");
        response.setAmount(request.getAmount());
        return response;
    }

    private void validateTransfer(Account from, Account to, TransferRequest request) {
        if (!from.isActive() || !to.isActive()) {
            throw new AccountNotActiveException("Account not active");
        }
        if (from.getId().equals(to.getId())) {
            throw new IllegalArgumentException("Accounts must be different");
        }
    }
}
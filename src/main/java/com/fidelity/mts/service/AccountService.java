package com.fidelity.mts.service;

import com.fidelity.mts.entity.Account;
import com.fidelity.mts.entity.TransactionLog;
import com.fidelity.mts.exceptions.AccountNotFoundException;
import com.fidelity.mts.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections; // Transaction history placeholder as query not defined in repo for this example
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }

    public BigDecimal getBalance(Long id) {
        return getAccount(id).getBalance();
    }

    // Note: Full transaction history query logic is implemented in Snowflake module usually,
    // but here we just need the method signature as per requirement.
    public List<Object> getTransactions(Long id) {
        return Collections.emptyList();
    }
}
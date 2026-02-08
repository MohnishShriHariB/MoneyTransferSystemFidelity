package com.fidelity.mts.dto;

import com.fidelity.mts.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class AccountResponse {
    private Long id;
    private String holderName;
    private BigDecimal balance;
    private AccountStatus status;
}
package com.bank.banking_portal.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.banking_portal.model.Account;
import com.bank.banking_portal.repository.AccountRepository;

@Service
public class BankService {

    private final AccountRepository accountRepository;

    public BankService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional
    public void createAccount(String holderName, BigDecimal initialBalance) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        accountRepository.createAccount(holderName.trim(), initialBalance);
    }

    @Transactional
    public void deposit(Long accountId, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = getAccountOrThrow(accountId);
        accountRepository.updateBalance(accountId, account.getBalance().add(amount));
    }

    @Transactional
    public void withdraw(Long accountId, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = getAccountOrThrow(accountId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds in Account #" + accountId);
        }
        accountRepository.updateBalance(accountId, account.getBalance().subtract(amount));
    }

    @Transactional(rollbackFor = Exception.class)
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        validatePositiveAmount(amount);

        if (fromAccountId.equals(toAccountId)) {
            throw new IllegalArgumentException("Source and destination accounts cannot be the same.");
        }

        Account source = getAccountOrThrow(fromAccountId);
        Account target = getAccountOrThrow(toAccountId);

        if (source.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds in Source Account #" + fromAccountId);
        }

        // Debit source and credit target within a single JDBC transaction
        accountRepository.updateBalance(fromAccountId, source.getBalance().subtract(amount));
        accountRepository.updateBalance(toAccountId, target.getBalance().add(amount));
    }

    private Account getAccountOrThrow(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account #" + accountId + " not found."));
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be greater than zero.");
        }
    }
}
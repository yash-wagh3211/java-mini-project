package com.bank.banking_portal.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.bank.banking_portal.model.Account;

@Repository
public class AccountRepository {

    private final JdbcTemplate jdbcTemplate;

    public AccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Account> accountRowMapper = (rs, rowNum) -> new Account(
            rs.getLong("account_id"),
            rs.getString("holder_name"),
            rs.getBigDecimal("balance")
    );

    public void createAccount(String holderName, BigDecimal initialBalance) {
        String sql = "INSERT INTO accounts (holder_name, balance) VALUES (?, ?)";
        jdbcTemplate.update(sql, holderName, initialBalance);
    }

    public Optional<Account> findById(Long accountId) {
        String sql = "SELECT account_id, holder_name, balance FROM accounts WHERE account_id = ?";
        List<Account> results = jdbcTemplate.query(sql, accountRowMapper, accountId);
        return results.stream().findFirst();
    }

    public List<Account> findAll() {
        String sql = "SELECT account_id, holder_name, balance FROM accounts ORDER BY account_id ASC";
        return jdbcTemplate.query(sql, accountRowMapper);
    }

    public int updateBalance(Long accountId, BigDecimal newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";
        return jdbcTemplate.update(sql, newBalance, accountId);
    }
}
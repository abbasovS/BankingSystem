package com.example.bankingsystem.controller;

import com.example.bankingsystem.entity.AccountEntity;
import com.example.bankingsystem.enums.Currency;
import com.example.bankingsystem.service.AccountService;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

import static lombok.AccessLevel.*;

@RestController
@RequestMapping
    @FieldDefaults(level = PRIVATE)
public class AccountController {

    AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountEntity> createAccount(@RequestBody Map<String, String> request) {
        Long userId = Long.valueOf(request.get("userId"));
        String accountNumber = request.get("accountNumber");
        Currency currency = Currency.valueOf(request.get("currency"));

        AccountEntity account = accountService.createAccount(userId, accountNumber, currency);
        return ResponseEntity.ok(account);
    }



    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountEntity> withdraw(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        BigDecimal amount = new BigDecimal(request.get("amount"));
        return ResponseEntity.ok(accountService.withdraw(id, amount));
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody Map<String, String> request) {
        Long fromAccountId = Long.valueOf(request.get("fromAccountId"));
        Long toAccountId = Long.valueOf(request.get("toAccountId"));
        BigDecimal amount = new BigDecimal(request.get("amount"));

        accountService.transfer(fromAccountId, toAccountId, amount);
        return ResponseEntity.ok("Transfer successful");
    }


    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountEntity> deposit(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        BigDecimal amount = new BigDecimal(request.get("amount"));
        return ResponseEntity.ok(accountService.deposit(id, amount));
    }
}

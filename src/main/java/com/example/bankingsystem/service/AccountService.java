package com.example.bankingsystem.service;

import com.example.bankingsystem.exception.InsufficientBalance;
import com.example.bankingsystem.exception.NotBeSame;
import com.example.bankingsystem.exception.NotFoundException;
import com.example.bankingsystem.repository.TransactionLogRepository;
import com.example.bankingsystem.entity.AccountEntity;
import com.example.bankingsystem.enums.Currency;
import com.example.bankingsystem.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountService {
    AccountRepository accountRepository;
    TransactionLogRepository transactionLogRepository;

  public AccountEntity createAccount(Long userId, String accountNumber, Currency currency) {
      AccountEntity account=new AccountEntity();
              account.setUserId(userId);
              account.setAccountNumber(accountNumber);
              account.setCurrency(currency);
              account.setBalance(BigDecimal.ZERO);
              account.setIsActive(true);
              account.setCreated(account.getCreated());
              account.setUpdated(account.getUpdated());
              return accountRepository.save(account);
  }


@Transactional
  public AccountEntity deposit( Long accountNumber, BigDecimal amount) {
    AccountEntity account = getAccount(accountNumber);
    account.setBalance(account.getBalance().add(amount));
    AccountEntity saved = accountRepository.save(account);

    return saved;
  }
    @Transactional
    public AccountEntity withdraw(Long accountId, BigDecimal amount) {
        AccountEntity account = getAccount(accountId);
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InsufficientBalance("Withdraw amount must be positive");
        }
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalance("Insufficient funds");
        }
        account.setBalance(account.getBalance().subtract(amount));

        return accountRepository.save(account);


    }



    private AccountEntity getAccount(Long id) {
        return accountRepository.findById(id).orElseThrow(()->new NotFoundException("Account not found"));

}


    @Transactional
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        if (fromAccountId.equals(toAccountId)) {
           throw   new NotBeSame("Source and destination accounts must be different");
        }
        withdraw(fromAccountId, amount);
        deposit(toAccountId, amount);
    }


}

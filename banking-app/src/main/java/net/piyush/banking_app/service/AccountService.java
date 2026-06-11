package net.piyush.banking_app.service;

import net.piyush.banking_app.dto.AccountDto;
import net.piyush.banking_app.entity.Account;

import java.util.List;

public interface AccountService {


AccountDto createAccount(AccountDto accountDto);
AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, double amount);

AccountDto withdraw(Long id,double amount);

List<AccountDto>getAllAccount();
}

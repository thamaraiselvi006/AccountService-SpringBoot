package com.infosys.service;

import java.util.List;

import com.infosys.entity.Account;

public interface AccountService {

    Account createAccount(Account account);

    List<Account> getAllAccounts();

    Account getAccountById(Long accountNumber);

    Account updateAccount(Long accountNumber, Account account);

    void deleteAccount(Long accountNumber);

}
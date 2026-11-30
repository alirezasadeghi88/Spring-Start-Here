package com.learn.ch13_rev2.service;

import com.learn.ch13_rev2.repository.AccountRepository;

@Service
public class TransferService {

    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
}

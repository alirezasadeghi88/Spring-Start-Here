package com.learn.ch14_rev2.service;

import com.learn.ch14_rev2.repository.AccountRepository;

@Service
public class TransferService {

    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
}

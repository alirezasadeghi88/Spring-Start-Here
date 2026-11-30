package com.learn.ch13_rev2.controller;

import com.learn.ch13_rev2.model.Account;
import com.learn.ch13_rev2.service.TransferService;

import java.util.List;

@RestController
public class AccountController {

    private final TransferService transferService;


    public AccountController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public void transferMoney(
            @RequestBody TransferRequest request
    ) {
        transferService.transferMoney(
                request.getSenderAccountId(),
                request.getReceiverAccountId(),
                request.getAmount());
    }

    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return transferService.getAllAccounts();
    }
}

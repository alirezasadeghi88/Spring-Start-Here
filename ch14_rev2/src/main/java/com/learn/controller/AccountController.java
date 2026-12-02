package com.learn.controller;

import com.learn.ch14_rev2.service.TransferService;

@RestController
public class AccountController {
    private final TransferService transferService;

    public AccountController(TransferService transferService) {
        this.transferService = transferService;
    }
}

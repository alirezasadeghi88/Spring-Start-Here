package com.learn.ch13_rev2.controller;

import com.learn.ch13_rev2.service.TransferService;

@RestController
public class AccountController {

    private final TransferService transferService;


    public AccountController(TransferService transferService) {
        this.transferService = transferService;
    }
}

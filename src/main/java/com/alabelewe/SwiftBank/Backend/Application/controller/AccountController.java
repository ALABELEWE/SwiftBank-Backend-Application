package com.alabelewe.SwiftBank.Backend.Application.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    @GetMapping("/account")
    public String getAccount(){
        return "Get account data from DB";
    }

}

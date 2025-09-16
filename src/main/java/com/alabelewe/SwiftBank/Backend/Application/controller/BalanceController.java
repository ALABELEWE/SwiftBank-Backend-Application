package com.alabelewe.SwiftBank.Backend.Application.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {

    @GetMapping("/balance")
    public String getBalance(){
        return "Get balance data from DB";
    }
}

package com.alabelewe.SwiftBank.Backend.Application.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardsController {

    @GetMapping("/cards")
    public String getCards(){
        return "Get cards data from DB";
    }
}

package com.alabelewe.SwiftBank.Backend.Application.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {


    @GetMapping("/contacts")
    public String getContact(){
        return "Get contact data from DB";
    }
}

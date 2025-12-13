package com.example.simplewebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet(){
        System.out.println("im");
        return "Welcome to Telusko";
    }
    @RequestMapping("/about")
    public String greeta(){
        return "Welcomes too Tabout";
    }
}

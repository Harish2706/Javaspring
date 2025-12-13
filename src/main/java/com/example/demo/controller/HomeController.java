package com.example.demo.controller;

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

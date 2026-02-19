package com.example.Greet_Microservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greet")
public class GreetController {

    @GetMapping("/greet")
    public String wish(){
        return "Good Morning";
    }

    @GetMapping("/test")
    public String test(){
        return "This is test";
    }
}

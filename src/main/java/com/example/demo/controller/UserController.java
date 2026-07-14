package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping(value = "api/v1")
public class UserController {
    @GetMapping("/getUser")
    public String getUser() {
        return "Hello from user Hi";
    }
//    @PostMapping("/addUser")
//    public String addUser() {
//
//    }
}

package com.coderz.conferencemanagementsystem.controller;

import com.coderz.conferencemanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    public String returnToken(@PathVariable String username){
        String token = userService.getToken(username);
        System.out.println(token);
        return token;
    }
}

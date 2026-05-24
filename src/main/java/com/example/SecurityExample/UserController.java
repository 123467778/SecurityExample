package com.example.SecurityExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
     UserService userService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){

        return userService.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody Users user){
        System.out.println(user.getPassword());
        System.out
                .println(user.getUsername());
        return userService.verify(user);
    }
}

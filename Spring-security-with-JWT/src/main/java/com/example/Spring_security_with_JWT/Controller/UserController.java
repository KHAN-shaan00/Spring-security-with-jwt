package com.example.Spring_security_with_JWT.Controller;

import com.example.Spring_security_with_JWT.Entity.User;
import com.example.Spring_security_with_JWT.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/add")
    public User addUser(@RequestBody User user){
       return userService.addUser(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.login(user);
    }

}

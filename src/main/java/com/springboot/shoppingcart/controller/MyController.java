package com.springboot.shoppingcart.controller;

import com.springboot.shoppingcart.entities.User;
import com.springboot.shoppingcart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MyController {
    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getUsers() {
        List<User> list = this.userService.getUsers();
        return list;
    }
    @PostMapping("/user")
    public List<User> addUser(@RequestBody User user) {
        List<User> list = this.userService.addUser(user);
        return list;
    }

}

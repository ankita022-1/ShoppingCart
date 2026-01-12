package com.springboot.shoppingcart.service;

import com.springboot.shoppingcart.entities.User;

import java.util.List;

public interface UserService {
    public List<User> addUser(User user);
    public List<User> getUsers();
}

package com.springboot.shoppingcart.service.servicesIMPL;

import com.springboot.shoppingcart.dao.UserRepository;
import com.springboot.shoppingcart.entities.User;
import com.springboot.shoppingcart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public List<User> addUser(User user) {
        userRepository.save(user);
        return userRepository.findAll();
    }

    @Override
    public List<User> getUsers() {
        List<User> users = userRepository.findAll();
        return users;
    }

}

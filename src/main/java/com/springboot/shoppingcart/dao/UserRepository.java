package com.springboot.shoppingcart.dao;

import com.springboot.shoppingcart.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {
}

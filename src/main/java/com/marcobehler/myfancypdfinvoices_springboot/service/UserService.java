package com.marcobehler.myfancypdfinvoices_springboot.service;

import com.marcobehler.myfancypdfinvoices_springboot.model.User;

import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class UserService {

    public User findById(String id) {
        String randomName = UUID.randomUUID().toString();
        // always "finds" the user, every user has a random name
        return new User(id, randomName);
    }
}
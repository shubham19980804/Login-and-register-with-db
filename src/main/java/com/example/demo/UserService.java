package com.example.demo;

import com.example.demo.model.Users;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	private UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    

    public Users findByLogin(String login) {
        return userRepository.findByLogin(login);
    }
    
    public Users saveUser(Users user) {
        return userRepository.save(user);
}}

package com.exp.oauth2.service;

import com.exp.oauth2.entity.User;
import com.exp.oauth2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User getOrCreateUser(String name, String email, String picture) {
        Optional<User> optionalUser = findByEmail(email);
        if (optionalUser.isPresent()) {
            return optionalUser.get();
        } else {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPicture(picture);
            return saveUser(user);
        }
    }
}
package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.model.entity.User;
import com.bastianpoloni.ticketmanagerbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerAgent(User user) {
        user.setId(UUID.randomUUID().toString());
        // Encriptar contraseña del agente
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return userRepository.save(user);
    }
}
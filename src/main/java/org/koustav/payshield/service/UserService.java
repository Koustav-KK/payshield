package org.koustav.payshield.service;

import org.koustav.payshield.entity.User;
import org.koustav.payshield.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public User createUser(User user)
    {
        user.setEmail(user.getEmail().toLowerCase());
        user.setCreatedAt(Instant.now());

        return userRepository.save(user);
    }
}

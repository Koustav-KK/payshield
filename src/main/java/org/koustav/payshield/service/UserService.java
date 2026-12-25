package org.koustav.payshield.service;

import org.koustav.payshield.entity.User;
import org.koustav.payshield.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        user.setId(null);
        user.setEmail(user.getEmail().toLowerCase());
        user.setCreatedAt(Instant.now());

        return userRepository.save(user);
    }

    public List<User> getAll() {
        List<User> userList = userRepository.findAll();

        return userList;
    }

    public User getUserById(Long id) {
        Optional<User> userList = userRepository.findById(id);

        if (userList.isPresent()) {
            return userList.get();
        }
        return null;
    }

    public User updateUser(Long id, User userReq) {
        Optional<User> existingUser = userRepository.findById(id);

        if (existingUser.isEmpty()) {
            return null;
        }

        User usertoSave = existingUser.get();
        usertoSave.setName(userReq.getName());
        usertoSave.setEmail(userReq.getEmail().toLowerCase());

        return userRepository.save(usertoSave);
    }
}

package org.koustav.payshield.service;

import org.koustav.payshield.entity.User;
import org.koustav.payshield.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final WalletService walletService;

    public UserService(UserRepository userRepository, WalletService walletService) {
        this.userRepository = userRepository;
        this.walletService = walletService;
    }


    @Transactional
    public User createUser(User user) {
        user.setDeleted(false);
        user.setId(null);
        user.setEmail(user.getEmail().toLowerCase());
        user.setCreatedAt(Instant.now());

        User savedUser = userRepository.save(user);
        walletService.createWallet(savedUser.getId());
        return savedUser;
    }

    public List<User> getAll() {
        List<User> userList = userRepository.findAllByAndIsDeletedFalse();

        return userList;
    }

    public User getUserById(Long id) {
        Optional<User> userList = userRepository.findByIdAndIsDeletedFalse(id);

        if (userList.isPresent()) {
            return userList.get();
        }
        return null;
    }

    public User updateUser(Long id, User userReq) {
        Optional<User> existingUser = userRepository.findByIdAndIsDeletedFalse(id);

        if (existingUser.isEmpty()) {
            return null;
        }

        User usertoSave = existingUser.get();
        usertoSave.setName(userReq.getName());
        usertoSave.setEmail(userReq.getEmail().toLowerCase());

        return userRepository.save(usertoSave);
    }

    public Boolean deleteUser(Long id) {
        Optional<User> existingUser = userRepository.findByIdAndIsDeletedFalse(id);

        if (existingUser.isEmpty()) {
            return false;
        }

        User userToDelete = existingUser.get();

        userToDelete.setDeleted(true);

        userRepository.save(userToDelete);

        return true;
    }

}

package org.koustav.payshield.service;

import org.koustav.payshield.dto.CreateUserRequest;
import org.koustav.payshield.dto.UpdateUserRequest;
import org.koustav.payshield.dto.UserResponse;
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
    public UserResponse createUser(CreateUserRequest createUserRequest) {

        User user = mapToEntity(createUserRequest);
        User savedUser = userRepository.save(user);
        walletService.createWallet(savedUser.getId());
        return mapToResponse(savedUser);
    }

    public List<UserResponse> getAll() {
        List<User> userList = userRepository.findAllByIsDeletedFalse();

        return userList.stream().
                map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        Optional<User> userList = userRepository.findByIdAndIsDeletedFalse(id);

        if (userList.isPresent()) {
            return mapToResponse(userList.get());
        }
        return null;
    }

    public UserResponse updateUser(Long id, UpdateUserRequest userReq) {
        Optional<User> existingUser = userRepository.findByIdAndIsDeletedFalse(id);

        if (existingUser.isEmpty()) {
            return null;
        }

        User usertoSave = existingUser.get();
        usertoSave.setName(userReq.getName());

        return mapToResponse(userRepository.save(usertoSave));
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

    private User mapToEntity(CreateUserRequest createUserRequest) {
        User user = new User();

        user.setName(createUserRequest.getName());
        user.setEmail(createUserRequest.getEmail().toLowerCase());
        user.setDeleted(false);
        user.setCreatedAt(Instant.now());

        return user;
    }

    private UserResponse mapToResponse(User user) {
        UserResponse userResp = new UserResponse();

        userResp.setId(user.getId());
        userResp.setName(user.getName());
        userResp.setEmail(user.getEmail());
        userResp.setCreatedAt(user.getCreatedAt());

        return userResp;
    }

}

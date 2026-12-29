package org.koustav.payshield.controller;

import jakarta.validation.Valid;
import org.koustav.payshield.dto.CreateUserRequest;
import org.koustav.payshield.dto.UpdateUserRequest;
import org.koustav.payshield.dto.UserResponse;
import org.koustav.payshield.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userService.createUser(createUserRequest);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllusers() {
        List<UserResponse> userList = userService.getAll();

        return ResponseEntity.ok(userList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse userList = userService.getUserById(id);

        return ResponseEntity.ok(userList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid
    @RequestBody UpdateUserRequest userReq) {
        UserResponse userResp = userService.updateUser(id, userReq);

        return ResponseEntity.ok(userResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }

}

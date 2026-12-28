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

        if (userList == null) {
            return ResponseEntity.status
                    (HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(userList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse userList = userService.getUserById(id);

        if (userList == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(userList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid
    @RequestBody UpdateUserRequest userReq) {
        UserResponse userResp = userService.updateUser(id, userReq);

        if (userResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(userResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        Boolean isDeleted = userService.deleteUser(id);

        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok("Record Deleted");
    }

}

package com.example.ecommerce.controller;

import com.example.ecommerce.model.User;
import com.example.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {

        List<User> users =
                userService.getUsers();

        return ResponseEntity.ok(users);

    }

    @PostMapping
    public ResponseEntity<User> saveUser(@RequestBody User user
    ) {


        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userService.save(user);


        return ResponseEntity.ok(savedUser);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id
    ) {

        userService.deleteUser(id);

        return ResponseEntity.ok("User deleted");

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateUser(
            @RequestBody User user,
            @PathVariable Long id
    ) {

        User updatedUser =
                userService.updateUser(user, id);

        return ResponseEntity.ok(updatedUser);

    }

}

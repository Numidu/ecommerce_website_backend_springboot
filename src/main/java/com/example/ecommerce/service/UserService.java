package com.example.ecommerce.service;



import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepo;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;



    public User save(User user) {


        return userRepo.save(user);
    }


    public List<User> getUsers() {

        return userRepo.findAll();

    }


    public void deleteUser(Long id) {

        userRepo.deleteById(id);

    }


    public User updateUser(
            User user,
            Long id
    ) {

        User existingUser = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setName(
                user.getName()
        );

        existingUser.setEmail(
                user.getEmail()
        );

        existingUser.setPassword(
                user.getPassword()
        );

        existingUser.setRole(
                user.getRole()
        );

        return userRepo.save(existingUser);

    }

    public User getUserByEmail(String email) {

        return userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found")
        );
    }

}

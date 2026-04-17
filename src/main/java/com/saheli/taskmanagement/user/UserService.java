package com.saheli.taskmanagement.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
//this is testing for git
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );



        user.setRole("USER");

        return userRepository.save(user);
    }

    public User loginUser(String username) {

    return userRepository.findByUsername(username)
            .orElseThrow(() ->
                    new RuntimeException(
                            "User not found"));
}
}
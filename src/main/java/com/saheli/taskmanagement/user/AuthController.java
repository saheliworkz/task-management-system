package com.saheli.taskmanagement.user;

import com.saheli.taskmanagement.jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser =
                userService.loginUser(user.getUsername());

        return jwtUtil.generateToken(
                existingUser.getUsername());
    }
}
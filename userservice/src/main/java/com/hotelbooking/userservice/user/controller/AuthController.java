package com.hotelbooking.userservice.user.controller;


import com.hotelbooking.userservice.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hotelbooking.userservice.user.dto.LoginRequest;
import com.hotelbooking.userservice.user.dto.UserPayload;
import com.hotelbooking.userservice.user.entity.UserEntity;
import com.hotelbooking.userservice.user.repository.UserRepository;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/signup")
    public String register(@RequestBody UserPayload payload) {

        UserEntity user = new UserEntity();
        user.setName(payload.getName());
        user.setEmailId(payload.getEmailId());
        user.setPassword(passwordEncoder.encode(payload.getPassword()));
        user.setDesignation(payload.getDesignation());
        user.setMobileNumber(payload.getMobileNumber());
        user.setAge(payload.getAge());
        user.setGender(payload.getGender());
        user.setUserId(payload.getEmailId());
        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        UserDetails user = (UserDetails) auth.getPrincipal();
        return jwtUtil.generateToken(user);
    }
}
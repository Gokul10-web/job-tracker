package com.gokul.jobtracker.service;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gokul.jobtracker.dto.LoginResponse;
import com.gokul.jobtracker.entity.User;
import com.gokul.jobtracker.repository.UserRepository;
import com.gokul.jobtracker.security.JwtService;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    // Register User
    public User registerUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");

        return userRepository.save(user);
    }

    // Login User
    public LoginResponse loginUser(String username, String password) {

        Optional<User> user = userRepository.findByUsername(username);

        if (user.isPresent()) {

            if (passwordEncoder.matches(password, user.get().getPassword())) {

                String token = jwtService.generateToken(username);

                return new LoginResponse(token);
            }
        }

        throw new RuntimeException("Invalid Username or Password");
    }

    // Load User for Spring Security
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User Not Found"));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singleton(
                        new SimpleGrantedAuthority(user.getRole()))
        );
    }
}
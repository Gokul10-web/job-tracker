package com.gokul.jobtracker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.gokul.jobtracker.repository.UserRepository;
import com.gokul.jobtracker.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.gokul.jobtracker.dto.LoginResponse;
import com.gokul.jobtracker.entity.User;
import java.util.Optional;
import com.gokul.jobtracker.dto.LoginResponse;
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
void testRegisterUser() {

    // Arrange
    User user = new User();
    user.setUsername("gokul");
    user.setPassword("123456");

    when(passwordEncoder.encode("123456"))
            .thenReturn("encodedPassword");

    when(userRepository.save(user))
            .thenReturn(user);

    // Act
    User savedUser = userService.registerUser(user);

    // Assert
    assertEquals("encodedPassword", savedUser.getPassword());
    assertEquals("USER", savedUser.getRole());

    verify(passwordEncoder).encode("123456");
    verify(userRepository).save(user);
}
@Test
void testLoginUser() {

    // Arrange
    User user = new User();
    user.setUsername("gokul");
    user.setPassword("encodedPassword");

    when(userRepository.findByUsername("gokul"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.matches("123456", "encodedPassword"))
            .thenReturn(true);

    when(jwtService.generateToken("gokul"))
            .thenReturn("dummy-jwt-token");

    // Act
    LoginResponse response =
            userService.loginUser("gokul", "123456");

    // Assert
    assertEquals("dummy-jwt-token", response.getToken());

    verify(userRepository).findByUsername("gokul");
    verify(passwordEncoder).matches("123456", "encodedPassword");
    verify(jwtService).generateToken("gokul");
}
@Test
void testLoginUser_InvalidPassword() {

    // Arrange
    User user = new User();
    user.setUsername("gokul");
    user.setPassword("encodedPassword");

    when(userRepository.findByUsername("gokul"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.matches("wrongPassword", "encodedPassword"))
            .thenReturn(false);

    // Act & Assert
    RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> userService.loginUser("gokul", "wrongPassword"));

    assertEquals("Invalid Username or Password", exception.getMessage());

    verify(userRepository).findByUsername("gokul");
    verify(passwordEncoder).matches("wrongPassword", "encodedPassword");
}
@Test
void testLoginUser_UserNotFound() {

    // Arrange
    when(userRepository.findByUsername("unknown"))
            .thenReturn(Optional.empty());

    // Act & Assert
    RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> userService.loginUser("unknown", "123456"));

    assertEquals("Invalid Username or Password", exception.getMessage());

    verify(userRepository).findByUsername("unknown");
}
}
package com.gameflix.gameflixauth;

import com.gameflix.gameflixauth.repository.UserRepository;
import com.gameflix.gameflixauth.service.AuthService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;

import com.gameflix.gameflixauth.dto.RegisterRequest;
import com.gameflix.gameflixauth.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.gameflix.gameflixauth.dto.LoginRequest;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtEncoder jwtEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_ShouldSaveNewUser() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Test User");
        request.setEmail("test@gmail.com");
        request.setPassword("password123");

        when(passwordEncoder.encode("password123")).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User result = authService.register(request);

        assertNotNull(result);
        assertEquals("test@gmail.com", result.getEmail());
        assertEquals("USER", result.getRole());
        assertEquals("INACTIVE", result.getSubscriptionStatus());
        assertEquals("hashedPassword", result.getPasswordHash());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void authenticate_ShouldReturnUser_WhenPasswordIsCorrect() {
        LoginRequest request = new LoginRequest();
        request.setEmail("test@gmail.com");
        request.setPassword("password123");

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPasswordHash("hashedPassword");

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("password123", "hashedPassword"))
                .thenReturn(true);

        User result = authService.authenticate(request);

        assertNotNull(result);
        assertEquals("test@gmail.com", result.getEmail());
    }

    @Test
    void authenticate_ShouldReturnNull_WhenPasswordIsIncorrect() {
        LoginRequest request = new LoginRequest();
        request.setEmail("test@gmail.com");
        request.setPassword("wrongPassword");

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPasswordHash("hashedPassword");

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("wrongPassword", "hashedPassword"))
                .thenReturn(false);

        User result = authService.authenticate(request);

        assertNull(result);
    }
}
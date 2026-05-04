package com.fintrack.service;

import com.fintrack.dto.AuthResponse;
import com.fintrack.dto.RegisterRequest;
import com.fintrack.exception.EmailAlreadyExistsException;
import com.fintrack.model.Role;
import com.fintrack.model.User;
import com.fintrack.repository.UserRepository;
import com.fintrack.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UserRepository repository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtService jwtService;
    @Mock private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthService service;

    @Test
    void register_shouldCreateUserSuccessfully() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Jean");
        request.setEmail("jean@test.com");
        request.setPassword("123456");

        User saved = User.builder()
                .id(1L)
                .name("Jean")
                .email("jean@test.com")
                .password("encoded")
                .role(Role.USER)
                .active(true)
                .build();

        when(repository.existsByEmail(request.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encoded");
        when(repository.save(any(User.class))).thenReturn(saved);
        when(jwtService.generateToken(any(User.class))).thenReturn("token");

        AuthResponse response = service.register(request);

        assertEquals("token", response.getToken());
        assertEquals("jean@test.com", response.getEmail());
        verify(repository).save(any(User.class));
    }

    @Test
    void register_shouldThrowWhenEmailExists() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Jean");
        request.setEmail("jean@test.com");
        request.setPassword("123456");

        when(repository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> service.register(request));
        verify(repository, never()).save(any());
    }
}

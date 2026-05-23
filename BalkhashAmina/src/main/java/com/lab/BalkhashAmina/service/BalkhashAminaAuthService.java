package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaLoginRequest;
import com.lab.BalkhashAmina.dto.request.BalkhashAminaUserRegisterRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaAuthResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import com.lab.BalkhashAmina.entity.enums.BalkhashAminaRole;
import com.lab.BalkhashAmina.exception.BalkhashAminaBadRequestException;
import com.lab.BalkhashAmina.repository.BalkhashAminaUserRepository;
import com.lab.BalkhashAmina.security.BalkhashAminaJwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BalkhashAminaAuthService {

    private final BalkhashAminaUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final BalkhashAminaJwtUtil jwtUtil;
    private final BalkhashAminaNotificationService notificationService;

    public BalkhashAminaAuthResponse register(BalkhashAminaUserRegisterRequest request) {
        log.info("Registering user: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BalkhashAminaBadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BalkhashAminaBadRequestException("Email already exists");
        }

        BalkhashAminaUser user = BalkhashAminaUser.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .studentId(request.getStudentId())
                .phoneNumber(request.getPhoneNumber())
                .role(BalkhashAminaRole.ROLE_STUDENT)
                .enabled(true)
                .build();

        userRepository.save(user);
        log.info("User registered successfully: {}", user.getUsername());

        notificationService.sendWelcomeEmail(user.getEmail(), user.getUsername());

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRole().name())
                .build();

        String token = jwtUtil.generateToken(userDetails);
        return new BalkhashAminaAuthResponse(token, user.getUsername(), user.getRole().name());
    }

    public BalkhashAminaAuthResponse login(BalkhashAminaLoginRequest request) {
        log.info("Login attempt: {}", request.getUsername());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        BalkhashAminaUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BalkhashAminaBadRequestException("User not found"));

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRole().name())
                .build();

        String token = jwtUtil.generateToken(userDetails);
        log.info("User logged in: {}", user.getUsername());
        return new BalkhashAminaAuthResponse(token, user.getUsername(), user.getRole().name());
    }
}
package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaLoginRequest;
import com.lab.BalkhashAmina.dto.request.BalkhashAminaUserRegisterRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaAuthResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class BalkhashAminaAuthController {

    private final BalkhashAminaAuthService authService;

    @PostMapping("/register")
    public ResponseEntity<BalkhashAminaAuthResponse> register(
            @Valid @RequestBody BalkhashAminaUserRegisterRequest request) {
        return new ResponseEntity<>(authService.register(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<BalkhashAminaAuthResponse> login(
            @Valid @RequestBody BalkhashAminaLoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
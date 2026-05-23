package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.response.BalkhashAminaUserResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class BalkhashAminaUserController {

    private final BalkhashAminaUserService userService;

    @GetMapping
    public ResponseEntity<List<BalkhashAminaUserResponse>> getAll() {
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalkhashAminaUserResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
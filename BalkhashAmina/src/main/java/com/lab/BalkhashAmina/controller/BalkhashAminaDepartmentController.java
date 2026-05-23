package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaDepartmentRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaDepartmentResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaDepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class BalkhashAminaDepartmentController {

    private final BalkhashAminaDepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<BalkhashAminaDepartmentResponse>> getAll() {
        return ResponseEntity.ok(departmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalkhashAminaDepartmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BalkhashAminaDepartmentResponse> create(
            @Valid @RequestBody BalkhashAminaDepartmentRequest request) {
        return new ResponseEntity<>(departmentService.create(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BalkhashAminaDepartmentResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody BalkhashAminaDepartmentRequest request) {
        return ResponseEntity.ok(departmentService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
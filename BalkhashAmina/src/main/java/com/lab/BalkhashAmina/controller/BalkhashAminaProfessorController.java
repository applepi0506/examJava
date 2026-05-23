package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaProfessorRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaProfessorResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class BalkhashAminaProfessorController {

    private final BalkhashAminaProfessorService professorService;

    @GetMapping
    public ResponseEntity<List<BalkhashAminaProfessorResponse>> getAll() {
        return ResponseEntity.ok(professorService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalkhashAminaProfessorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(professorService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BalkhashAminaProfessorResponse> create(
            @Valid @RequestBody BalkhashAminaProfessorRequest request) {
        return new ResponseEntity<>(professorService.create(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BalkhashAminaProfessorResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody BalkhashAminaProfessorRequest request) {
        return ResponseEntity.ok(professorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        professorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
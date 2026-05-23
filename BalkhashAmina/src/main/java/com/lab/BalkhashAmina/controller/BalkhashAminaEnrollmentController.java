package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaEnrollmentRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaEnrollmentResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaEnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class BalkhashAminaEnrollmentController {

    private final BalkhashAminaEnrollmentService enrollmentService;

    @GetMapping
    public ResponseEntity<List<BalkhashAminaEnrollmentResponse>> getAll(
            @RequestParam(required = false) Long userId) {
        if (userId != null) {
            return ResponseEntity.ok(enrollmentService.getByUserId(userId));
        }
        return ResponseEntity.ok(enrollmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalkhashAminaEnrollmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BalkhashAminaEnrollmentResponse> enroll(
            @Valid @RequestBody BalkhashAminaEnrollmentRequest request) {
        return new ResponseEntity<>(enrollmentService.enroll(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<BalkhashAminaEnrollmentResponse> complete(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.complete(id));
    }

    @PutMapping("/{id}/drop")
    public ResponseEntity<BalkhashAminaEnrollmentResponse> drop(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.drop(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
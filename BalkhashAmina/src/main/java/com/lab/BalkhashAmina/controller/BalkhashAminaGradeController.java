package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaGradeRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaGradeResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaGradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class BalkhashAminaGradeController {

    private final BalkhashAminaGradeService gradeService;

    @GetMapping
    public ResponseEntity<List<BalkhashAminaGradeResponse>> getAll(
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Long userId) {
        if (courseId != null) {
            return ResponseEntity.ok(gradeService.getByCourseId(courseId));
        }
        if (userId != null) {
            return ResponseEntity.ok(gradeService.getByUserId(userId));
        }
        return ResponseEntity.ok(gradeService.getAll());
    }

    @PostMapping
    public ResponseEntity<BalkhashAminaGradeResponse> create(
            @Valid @RequestBody BalkhashAminaGradeRequest request) {
        return new ResponseEntity<>(gradeService.create(request), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
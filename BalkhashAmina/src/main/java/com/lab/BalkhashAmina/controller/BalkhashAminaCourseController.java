package com.lab.BalkhashAmina.controller;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaCourseRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaCourseResponse;
import com.lab.BalkhashAmina.service.BalkhashAminaCourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class BalkhashAminaCourseController {

    private final BalkhashAminaCourseService courseService;

    @GetMapping
    public ResponseEntity<Page<BalkhashAminaCourseResponse>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long departmentId,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(courseService.getAll(search, departmentId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalkhashAminaCourseResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<BalkhashAminaCourseResponse> create(
            @Valid @RequestBody BalkhashAminaCourseRequest request) {
        return new ResponseEntity<>(courseService.create(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BalkhashAminaCourseResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody BalkhashAminaCourseRequest request) {
        return ResponseEntity.ok(courseService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
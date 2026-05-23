package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaDepartmentRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaDepartmentResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaDepartment;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaDepartmentMapper;
import com.lab.BalkhashAmina.repository.BalkhashAminaDepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BalkhashAminaDepartmentService {

    private final BalkhashAminaDepartmentRepository departmentRepository;
    private final BalkhashAminaDepartmentMapper departmentMapper;

    public List<BalkhashAminaDepartmentResponse> getAll() {
        log.info("Fetching all departments");
        return departmentRepository.findAll().stream()
                .map(departmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BalkhashAminaDepartmentResponse getById(Long id) {
        log.info("Fetching department with id {}", id);
        return departmentMapper.toResponse(findDepartmentById(id));
    }

    public BalkhashAminaDepartmentResponse create(BalkhashAminaDepartmentRequest request) {
        log.info("Creating department: {}", request.getName());
        BalkhashAminaDepartment department = departmentMapper.toEntity(request);
        BalkhashAminaDepartment saved = departmentRepository.save(department);
        return departmentMapper.toResponse(saved);
    }

    public BalkhashAminaDepartmentResponse update(Long id, BalkhashAminaDepartmentRequest request) {
        log.info("Updating department with id {}", id);
        BalkhashAminaDepartment department = findDepartmentById(id);
        departmentMapper.updateEntity(department, request);
        return departmentMapper.toResponse(departmentRepository.save(department));
    }

    public void delete(Long id) {
        log.info("Deleting department with id {}", id);
        departmentRepository.delete(findDepartmentById(id));
    }

    public BalkhashAminaDepartment findDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Department with id " + id + " not found"));
    }
}
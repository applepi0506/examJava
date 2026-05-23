package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaCourseRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaCourseResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaCourse;
import com.lab.BalkhashAmina.entity.BalkhashAminaDepartment;
import com.lab.BalkhashAmina.entity.BalkhashAminaProfessor;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaCourseMapper;
import com.lab.BalkhashAmina.repository.BalkhashAminaCourseRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaDepartmentRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaProfessorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BalkhashAminaCourseService {

    private final BalkhashAminaCourseRepository courseRepository;
    private final BalkhashAminaDepartmentRepository departmentRepository;
    private final BalkhashAminaProfessorRepository professorRepository;
    private final BalkhashAminaCourseMapper courseMapper;

    public Page<BalkhashAminaCourseResponse> getAll(String search, Long departmentId, Pageable pageable) {
        log.info("Fetching courses with search={}, departmentId={}, pageable={}", search, departmentId, pageable);

        Page<BalkhashAminaCourse> courses;

        if (search != null && !search.isBlank()) {
            courses = courseRepository.findByTitleContainingIgnoreCase(search, pageable);
        } else if (departmentId != null) {
            courses = courseRepository.findByDepartmentId(departmentId, pageable);
        } else {
            courses = courseRepository.findAll(pageable);
        }

        return courses.map(courseMapper::toResponse);
    }

    public BalkhashAminaCourseResponse getById(Long id) {
        log.info("Fetching course with id {}", id);
        return courseMapper.toResponse(findCourseById(id));
    }

    public BalkhashAminaCourseResponse create(BalkhashAminaCourseRequest request) {
        log.info("Creating course: {}", request.getTitle());
        BalkhashAminaCourse course = courseMapper.toEntity(request);

        if (request.getDepartmentId() != null) {
            BalkhashAminaDepartment department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                            "Department with id " + request.getDepartmentId() + " not found"));
            course.setDepartment(department);
        }

        if (request.getProfessorIds() != null && !request.getProfessorIds().isEmpty()) {
            Set<BalkhashAminaProfessor> professors = new HashSet<>(professorRepository.findAllById(request.getProfessorIds()));
            course.setProfessors(professors);
        }

        return courseMapper.toResponse(courseRepository.save(course));
    }

    public BalkhashAminaCourseResponse update(Long id, BalkhashAminaCourseRequest request) {
        log.info("Updating course with id {}", id);
        BalkhashAminaCourse course = findCourseById(id);
        courseMapper.updateEntity(course, request);

        if (request.getDepartmentId() != null) {
            BalkhashAminaDepartment department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                            "Department with id " + request.getDepartmentId() + " not found"));
            course.setDepartment(department);
        }

        if (request.getProfessorIds() != null) {
            Set<BalkhashAminaProfessor> professors = new HashSet<>(professorRepository.findAllById(request.getProfessorIds()));
            course.setProfessors(professors);
        }

        return courseMapper.toResponse(courseRepository.save(course));
    }

    public void delete(Long id) {
        log.info("Deleting course with id {}", id);
        courseRepository.delete(findCourseById(id));
    }

    public BalkhashAminaCourse findCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Course with id " + id + " not found"));
    }
}
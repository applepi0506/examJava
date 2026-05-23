package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaEnrollmentRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaEnrollmentResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaCourse;
import com.lab.BalkhashAmina.entity.BalkhashAminaEnrollment;
import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import com.lab.BalkhashAmina.entity.enums.BalkhashAminaEnrollmentStatus;
import com.lab.BalkhashAmina.exception.BalkhashAminaBadRequestException;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaEnrollmentMapper;
import com.lab.BalkhashAmina.repository.BalkhashAminaCourseRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaEnrollmentRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BalkhashAminaEnrollmentService {

    private final BalkhashAminaEnrollmentRepository enrollmentRepository;
    private final BalkhashAminaUserRepository userRepository;
    private final BalkhashAminaCourseRepository courseRepository;
    private final BalkhashAminaEnrollmentMapper enrollmentMapper;

    public List<BalkhashAminaEnrollmentResponse> getAll() {
        log.info("Fetching all enrollments");
        return enrollmentRepository.findAll().stream()
                .map(enrollmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BalkhashAminaEnrollmentResponse> getByUserId(Long userId) {
        log.info("Fetching enrollments for user {}", userId);
        return enrollmentRepository.findByUserId(userId).stream()
                .map(enrollmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BalkhashAminaEnrollmentResponse getById(Long id) {
        return enrollmentMapper.toResponse(findEnrollmentById(id));
    }

    public BalkhashAminaEnrollmentResponse enroll(BalkhashAminaEnrollmentRequest request) {
        log.info("Enrolling user {} to course {}", request.getUserId(), request.getCourseId());

        BalkhashAminaUser user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "User with id " + request.getUserId() + " not found"));

        BalkhashAminaCourse course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Course with id " + request.getCourseId() + " not found"));

        if (course.getAvailableSeats() <= 0) {
            throw new BalkhashAminaBadRequestException("No available seats in this course");
        }

        course.setAvailableSeats(course.getAvailableSeats() - 1);
        courseRepository.save(course);

        BalkhashAminaEnrollment enrollment = BalkhashAminaEnrollment.builder()
                .user(user)
                .course(course)
                .enrollmentDate(LocalDate.now())
                .status(BalkhashAminaEnrollmentStatus.ACTIVE)
                .build();

        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    public BalkhashAminaEnrollmentResponse complete(Long enrollmentId) {
        log.info("Completing enrollment {}", enrollmentId);
        BalkhashAminaEnrollment enrollment = findEnrollmentById(enrollmentId);

        if (enrollment.getStatus() != BalkhashAminaEnrollmentStatus.ACTIVE) {
            throw new BalkhashAminaBadRequestException("Enrollment is not active");
        }

        enrollment.setStatus(BalkhashAminaEnrollmentStatus.COMPLETED);
        enrollment.setCompletionDate(LocalDate.now());

        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    public BalkhashAminaEnrollmentResponse drop(Long enrollmentId) {
        log.info("Dropping enrollment {}", enrollmentId);
        BalkhashAminaEnrollment enrollment = findEnrollmentById(enrollmentId);

        if (enrollment.getStatus() != BalkhashAminaEnrollmentStatus.ACTIVE) {
            throw new BalkhashAminaBadRequestException("Enrollment is not active");
        }

        enrollment.setStatus(BalkhashAminaEnrollmentStatus.DROPPED);

        BalkhashAminaCourse course = enrollment.getCourse();
        course.setAvailableSeats(course.getAvailableSeats() + 1);
        courseRepository.save(course);

        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    public void delete(Long id) {
        log.info("Deleting enrollment {}", id);
        enrollmentRepository.delete(findEnrollmentById(id));
    }

    public BalkhashAminaEnrollment findEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Enrollment with id " + id + " not found"));
    }
}
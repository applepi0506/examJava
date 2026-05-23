package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaGradeRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaGradeResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaCourse;
import com.lab.BalkhashAmina.entity.BalkhashAminaGrade;
import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaGradeMapper;
import com.lab.BalkhashAmina.repository.BalkhashAminaCourseRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaGradeRepository;
import com.lab.BalkhashAmina.repository.BalkhashAminaUserRepository;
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
public class BalkhashAminaGradeService {

    private final BalkhashAminaGradeRepository gradeRepository;
    private final BalkhashAminaUserRepository userRepository;
    private final BalkhashAminaCourseRepository courseRepository;
    private final BalkhashAminaGradeMapper gradeMapper;

    public List<BalkhashAminaGradeResponse> getAll() {
        log.info("Fetching all grades");
        return gradeRepository.findAll().stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BalkhashAminaGradeResponse> getByCourseId(Long courseId) {
        return gradeRepository.findByCourseId(courseId).stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BalkhashAminaGradeResponse> getByUserId(Long userId) {
        return gradeRepository.findByUserId(userId).stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BalkhashAminaGradeResponse create(BalkhashAminaGradeRequest request) {
        log.info("Creating grade: userId={}, courseId={}", request.getUserId(), request.getCourseId());

        BalkhashAminaUser user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "User with id " + request.getUserId() + " not found"));

        BalkhashAminaCourse course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Course with id " + request.getCourseId() + " not found"));

        BalkhashAminaGrade grade = BalkhashAminaGrade.builder()
                .user(user)
                .course(course)
                .score(request.getScore())
                .letterGrade(request.getLetterGrade())
                .feedback(request.getFeedback())
                .build();

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public void delete(Long id) {
        log.info("Deleting grade {}", id);
        BalkhashAminaGrade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Grade with id " + id + " not found"));
        gradeRepository.delete(grade);
    }
}
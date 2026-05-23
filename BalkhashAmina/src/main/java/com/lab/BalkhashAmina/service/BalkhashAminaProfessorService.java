package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaProfessorRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaProfessorResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaProfessor;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaProfessorMapper;
import com.lab.BalkhashAmina.repository.BalkhashAminaProfessorRepository;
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
public class BalkhashAminaProfessorService {

    private final BalkhashAminaProfessorRepository professorRepository;
    private final BalkhashAminaProfessorMapper professorMapper;

    public List<BalkhashAminaProfessorResponse> getAll() {
        log.info("Fetching all professors");
        return professorRepository.findAll().stream()
                .map(professorMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BalkhashAminaProfessorResponse getById(Long id) {
        log.info("Fetching professor with id {}", id);
        return professorMapper.toResponse(findProfessorById(id));
    }

    public BalkhashAminaProfessorResponse create(BalkhashAminaProfessorRequest request) {
        log.info("Creating professor: {} {}", request.getFirstName(), request.getLastName());
        BalkhashAminaProfessor professor = professorMapper.toEntity(request);
        return professorMapper.toResponse(professorRepository.save(professor));
    }

    public BalkhashAminaProfessorResponse update(Long id, BalkhashAminaProfessorRequest request) {
        log.info("Updating professor with id {}", id);
        BalkhashAminaProfessor professor = findProfessorById(id);
        professorMapper.updateEntity(professor, request);
        return professorMapper.toResponse(professorRepository.save(professor));
    }

    public void delete(Long id) {
        log.info("Deleting professor with id {}", id);
        professorRepository.delete(findProfessorById(id));
    }

    public BalkhashAminaProfessor findProfessorById(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "Professor with id " + id + " not found"));
    }
}
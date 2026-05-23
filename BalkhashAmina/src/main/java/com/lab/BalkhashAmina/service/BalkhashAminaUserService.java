package com.lab.BalkhashAmina.service;

import com.lab.BalkhashAmina.dto.response.BalkhashAminaUserResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import com.lab.BalkhashAmina.exception.BalkhashAminaResourceNotFoundException;
import com.lab.BalkhashAmina.mapper.BalkhashAminaUserMapper;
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
public class BalkhashAminaUserService {

    private final BalkhashAminaUserRepository userRepository;
    private final BalkhashAminaUserMapper userMapper;

    public List<BalkhashAminaUserResponse> getAll() {
        log.info("Fetching all users");
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BalkhashAminaUserResponse getById(Long id) {
        log.info("Fetching user with id {}", id);
        return userMapper.toResponse(findUserById(id));
    }

    public void delete(Long id) {
        log.info("Deleting user with id {}", id);
        userRepository.delete(findUserById(id));
    }

    public BalkhashAminaUser findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BalkhashAminaResourceNotFoundException(
                        "User with id " + id + " not found"));
    }
}
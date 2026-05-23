package com.lab.BalkhashAmina.mapper;

import com.lab.BalkhashAmina.dto.response.BalkhashAminaUserResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import org.springframework.stereotype.Component;

@Component
public class BalkhashAminaUserMapper {

    public BalkhashAminaUserResponse toResponse(BalkhashAminaUser entity) {
        BalkhashAminaUserResponse response = new BalkhashAminaUserResponse();
        response.setId(entity.getId());
        response.setUsername(entity.getUsername());
        response.setEmail(entity.getEmail());
        response.setFirstName(entity.getFirstName());
        response.setLastName(entity.getLastName());
        response.setStudentId(entity.getStudentId());
        response.setPhoneNumber(entity.getPhoneNumber());
        response.setAvatarUrl(entity.getAvatarUrl());
        response.setRole(entity.getRole());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}

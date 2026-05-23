package com.lab.BalkhashAmina.mapper;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaDepartmentRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaDepartmentResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaDepartment;
import org.springframework.stereotype.Component;

@Component
public class BalkhashAminaDepartmentMapper {

    public BalkhashAminaDepartmentResponse toResponse(BalkhashAminaDepartment entity) {
        BalkhashAminaDepartmentResponse response = new BalkhashAminaDepartmentResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setDescription(entity.getDescription());
        response.setHeadOfDepartment(entity.getHeadOfDepartment());
        return response;
    }

    public BalkhashAminaDepartment toEntity(BalkhashAminaDepartmentRequest request) {
        BalkhashAminaDepartment entity = new BalkhashAminaDepartment();
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setHeadOfDepartment(request.getHeadOfDepartment());
        return entity;
    }

    public void updateEntity(BalkhashAminaDepartment entity, BalkhashAminaDepartmentRequest request) {
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setHeadOfDepartment(request.getHeadOfDepartment());
    }
}

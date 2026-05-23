package com.lab.BalkhashAmina.mapper;

import com.lab.BalkhashAmina.dto.request.BalkhashAminaProfessorRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaProfessorResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaProfessor;
import org.springframework.stereotype.Component;

@Component
public class BalkhashAminaProfessorMapper {

    public BalkhashAminaProfessorResponse toResponse(BalkhashAminaProfessor entity) {
        BalkhashAminaProfessorResponse response = new BalkhashAminaProfessorResponse();
        response.setId(entity.getId());
        response.setFirstName(entity.getFirstName());
        response.setLastName(entity.getLastName());
        response.setEmail(entity.getEmail());
        response.setHireDate(entity.getHireDate());
        response.setSpecialization(entity.getSpecialization());
        response.setAcademicTitle(entity.getAcademicTitle());
        return response;
    }

    public BalkhashAminaProfessor toEntity(BalkhashAminaProfessorRequest request) {
        BalkhashAminaProfessor entity = new BalkhashAminaProfessor();
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setHireDate(request.getHireDate());
        entity.setSpecialization(request.getSpecialization());
        entity.setAcademicTitle(request.getAcademicTitle());
        return entity;
    }

    public void updateEntity(BalkhashAminaProfessor entity, BalkhashAminaProfessorRequest request) {
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setHireDate(request.getHireDate());
        entity.setSpecialization(request.getSpecialization());
        entity.setAcademicTitle(request.getAcademicTitle());
    }
}

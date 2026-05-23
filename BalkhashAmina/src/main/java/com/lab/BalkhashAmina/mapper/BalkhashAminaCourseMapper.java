package com.lab.BalkhashAmina.mapper;


import com.lab.BalkhashAmina.dto.request.BalkhashAminaCourseRequest;
import com.lab.BalkhashAmina.dto.response.BalkhashAminaCourseResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaCourse;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class BalkhashAminaCourseMapper {

    public BalkhashAminaCourseResponse toResponse(BalkhashAminaCourse entity) {
        BalkhashAminaCourseResponse response = new BalkhashAminaCourseResponse();
        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setCourseCode(entity.getCourseCode());
        response.setDescription(entity.getDescription());
        response.setCredits(entity.getCredits());
        response.setMaxStudents(entity.getMaxStudents());
        response.setAvailableSeats(entity.getAvailableSeats());
        response.setSemester(entity.getSemester());
        response.setSyllabusUrl(entity.getSyllabusUrl());

        if (entity.getDepartment() != null) {
            response.setDepartmentName(entity.getDepartment().getName());
        }

        if (entity.getProfessors() != null) {
            response.setProfessorNames(
                    entity.getProfessors().stream()
                            .map(p -> p.getFirstName() + " " + p.getLastName())
                            .collect(Collectors.toSet())
            );
        }

        return response;
    }

    public BalkhashAminaCourse toEntity(BalkhashAminaCourseRequest request) {
        BalkhashAminaCourse entity = new BalkhashAminaCourse();
        entity.setTitle(request.getTitle());
        entity.setCourseCode(request.getCourseCode());
        entity.setDescription(request.getDescription());
        entity.setCredits(request.getCredits() != null ? request.getCredits() : 3);
        entity.setMaxStudents(request.getMaxStudents());
        entity.setAvailableSeats(request.getMaxStudents());
        entity.setSemester(request.getSemester());
        return entity;
    }

    public void updateEntity(BalkhashAminaCourse entity, BalkhashAminaCourseRequest request) {
        entity.setTitle(request.getTitle());
        entity.setCourseCode(request.getCourseCode());
        entity.setDescription(request.getDescription());
        if (request.getCredits() != null) {
            entity.setCredits(request.getCredits());
        }
        entity.setMaxStudents(request.getMaxStudents());
        entity.setSemester(request.getSemester());
    }
}

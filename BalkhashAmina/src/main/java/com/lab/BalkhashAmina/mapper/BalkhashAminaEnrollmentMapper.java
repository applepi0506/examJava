package com.lab.BalkhashAmina.mapper;

import com.lab.BalkhashAmina.dto.response.BalkhashAminaEnrollmentResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaEnrollment;
import org.springframework.stereotype.Component;

@Component
public class BalkhashAminaEnrollmentMapper {

    public BalkhashAminaEnrollmentResponse toResponse(BalkhashAminaEnrollment entity) {
        BalkhashAminaEnrollmentResponse response = new BalkhashAminaEnrollmentResponse();
        response.setId(entity.getId());
        response.setUserId(entity.getUser().getId());
        response.setUsername(entity.getUser().getUsername());
        response.setCourseId(entity.getCourse().getId());
        response.setCourseTitle(entity.getCourse().getTitle());
        response.setEnrollmentDate(entity.getEnrollmentDate());
        response.setCompletionDate(entity.getCompletionDate());
        response.setStatus(entity.getStatus());
        response.setNotes(entity.getNotes());
        return response;
    }
}

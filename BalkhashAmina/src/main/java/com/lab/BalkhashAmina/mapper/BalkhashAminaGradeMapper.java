package com.lab.BalkhashAmina.mapper;

import com.lab.BalkhashAmina.dto.response.BalkhashAminaGradeResponse;
import com.lab.BalkhashAmina.entity.BalkhashAminaGrade;
import org.springframework.stereotype.Component;

@Component
public class BalkhashAminaGradeMapper {

    public BalkhashAminaGradeResponse toResponse(BalkhashAminaGrade entity) {
        BalkhashAminaGradeResponse response = new BalkhashAminaGradeResponse();
        response.setId(entity.getId());
        response.setUserId(entity.getUser().getId());
        response.setUsername(entity.getUser().getUsername());
        response.setCourseId(entity.getCourse().getId());
        response.setCourseTitle(entity.getCourse().getTitle());
        response.setScore(entity.getScore());
        response.setLetterGrade(entity.getLetterGrade());
        response.setFeedback(entity.getFeedback());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}

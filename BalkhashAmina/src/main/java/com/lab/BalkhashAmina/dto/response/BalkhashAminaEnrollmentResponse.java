package com.lab.BalkhashAmina.dto.response;

import com.lab.BalkhashAmina.entity.enums.BalkhashAminaEnrollmentStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BalkhashAminaEnrollmentResponse {
    private Long id;
    private Long userId;
    private String username;
    private Long courseId;
    private String courseTitle;
    private LocalDate enrollmentDate;
    private LocalDate completionDate;
    private BalkhashAminaEnrollmentStatus status;
    private String notes;
}

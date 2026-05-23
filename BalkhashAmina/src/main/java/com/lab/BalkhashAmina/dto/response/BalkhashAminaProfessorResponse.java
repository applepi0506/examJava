package com.lab.BalkhashAmina.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BalkhashAminaProfessorResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate hireDate;
    private String specialization;
    private String academicTitle;
}

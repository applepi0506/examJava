package com.lab.BalkhashAmina.dto.response;

import com.lab.BalkhashAmina.entity.enums.BalkhashAminaRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BalkhashAminaUserResponse {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String studentId;
    private String phoneNumber;
    private String avatarUrl;
    private BalkhashAminaRole role;
    private LocalDateTime createdAt;
}

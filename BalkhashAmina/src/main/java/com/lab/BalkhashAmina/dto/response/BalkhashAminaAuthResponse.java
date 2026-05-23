package com.lab.BalkhashAmina.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BalkhashAminaAuthResponse {
    private String token;
    private String username;
    private String role;
}

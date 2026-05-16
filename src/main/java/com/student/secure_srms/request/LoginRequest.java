package com.student.secure_srms.request;

import lombok.Data;

@Data
public class LoginRequest {

    private String name;
    private String password;
}

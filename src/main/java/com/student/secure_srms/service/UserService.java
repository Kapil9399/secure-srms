package com.student.secure_srms.service;

import com.student.secure_srms.entity.User;
import com.student.secure_srms.request.LoginRequest;
import com.student.secure_srms.request.UserRequest;

public interface UserService {
    public String registerUser(UserRequest req);

    public String loginUser(LoginRequest req);

}

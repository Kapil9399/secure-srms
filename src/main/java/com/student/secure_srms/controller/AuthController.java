package com.student.secure_srms.controller;

import com.student.secure_srms.entity.User;
import com.student.secure_srms.repository.UserRepository;
import com.student.secure_srms.request.LoginRequest;
import com.student.secure_srms.request.UserRequest;
import com.student.secure_srms.security.JwtUtil;
import com.student.secure_srms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/wel")
    public String show()
    {
        return "welcome";
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRequest req)
    {
        String response = userService.registerUser(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest req)
    {
        String res= userService.loginUser(req);

        return ResponseEntity.status(HttpStatus.OK).body(res);
    }


}

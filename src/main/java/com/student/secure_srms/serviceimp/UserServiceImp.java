package com.student.secure_srms.serviceimp;

import com.student.secure_srms.entity.User;
import com.student.secure_srms.repository.UserRepository;
import com.student.secure_srms.request.LoginRequest;
import com.student.secure_srms.request.UserRequest;
import com.student.secure_srms.security.JwtUtil;
import com.student.secure_srms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public User registerUser(UserRequest req) {
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole());
        return userRepository.save(user);
        //return "user register successful";
    }

    @Override
    public String loginUser(LoginRequest req) {

        Optional<User> user = userRepository.findByName(req.getName());

        if(user == null){
            throw new RuntimeException("user not found");
        }

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getName(),
                        req.getPassword()
                )
        );

        if(    auth.isAuthenticated())
        {
            return jwtUtil.generateToken(user.get().getName(),user.get().getRole());
        }

     return "user not valid";
    }


}

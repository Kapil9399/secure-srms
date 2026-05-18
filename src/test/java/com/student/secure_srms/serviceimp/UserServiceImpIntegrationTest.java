package com.student.secure_srms.serviceimp;

import com.student.secure_srms.entity.User;
import com.student.secure_srms.repository.UserRepository;
import com.student.secure_srms.request.UserRequest;
import com.student.secure_srms.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class UserServiceImpIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;


    @Test
    void testRegisterUserIntegration()
    {

        UserRequest userRequest = new UserRequest();

        userRequest.setName("abc");
        userRequest.setEmail("abc@gmail.com");
        userRequest.setPassword("abc@123");
        userRequest.setRole("ROLE_USER");

        userService.registerUser(userRequest);

        Optional<User> result = userRepository.findByName("abc");

        assertTrue(result.isPresent());
        assertEquals("abc",result.get().getName());
    }
}

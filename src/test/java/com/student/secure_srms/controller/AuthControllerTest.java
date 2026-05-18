package com.student.secure_srms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.secure_srms.entity.User;
import com.student.secure_srms.repository.UserRepository;
import com.student.secure_srms.request.UserRequest;
import com.student.secure_srms.security.JwtUtil;
import com.student.secure_srms.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private JwtUtil jwtUtil;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testRegisterUser() throws Exception {
        UserRequest userRequest =  new UserRequest();

        userRequest.setName("anc");
        userRequest.setEmail("abc@gmail.com");
        userRequest.setPassword("abc@123");
        userRequest.setRole("ROLE_USER");

        User user = new User();

        user.setId(1L);
        user.setName("abc");
        user.setEmail("abc@gmail.com");
        user.setPassword("abc@123");
        user.setRole("ROLE_USER");

        when(userService.registerUser(userRequest)).thenReturn(user);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("abc"))
                .andExpect(jsonPath("$.email").value("abc@gmail.com"));
    }

}

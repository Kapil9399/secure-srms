package com.student.secure_srms.serviceimp;

import com.student.secure_srms.entity.User;
import com.student.secure_srms.repository.UserRepository;
import com.student.secure_srms.request.UserRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceImpTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImp userService;

    @Test
    void isUserRegisterSuccessfully()
    {
        UserRequest userReq = new UserRequest();

      userReq.setName("abc");
      userReq.setEmail("abc@gmail.com");
      userReq.setPassword("abc@123");
      userReq.setRole("ROLE_USER");
      when(passwordEncoder.encode("abc@123")).thenReturn("encodedPassword");

      User user = new User();
      user.setId(1L);
      user.setName("abc");
      user.setEmail("abc@gmail.com");
      user.setPassword("encodedPassword");
      user.setRole("ROLE_USER");

      when(userRepository.save(any(User.class))).thenReturn(user);

      User added = userService.registerUser(userReq);

      assertNotNull(added);
      assertEquals(user,added);
    }
}

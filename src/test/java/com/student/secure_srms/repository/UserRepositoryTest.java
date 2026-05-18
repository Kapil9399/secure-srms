package com.student.secure_srms.repository;

import com.student.secure_srms.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByName()
    {
        User user = new User();

        user.setName("abc");
        user.setEmail("abc@gmail.com");
        user.setPassword("abc@123");
        user.setRole("ROLE_USER");

        userRepository.save(user);

        Optional<User> result = userRepository.findByName("abc");

        assertTrue(result.isPresent());
        assertEquals("abc",result.get().getName());

    }

}

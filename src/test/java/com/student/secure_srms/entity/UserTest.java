package com.student.secure_srms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserTest {

    @Test
    void testUserAllArgsConstructor()
    {
        User user = new User(
                1L,
                "abc",
                "abc@gmail.com",
                "abc@123",
                "ROLE_USER"
        );

        assertEquals(1L,user.getId());
        assertEquals("abc",user.getName());
        assertEquals("abc@gmail.com",user.getEmail());
        assertEquals("abc@123",user.getPassword());
        assertEquals("ROLE_USER",user.getRole());

    }

    @Test
    void testUserGetterSetterMethod()
    {
        User user = new User();

        user.setId(1L);
        user.setName("xyz");
        user.setEmail("xyz@gmail.com");
        user.setPassword("xyz@123");
        user.setRole("ROLE_USER");

        assertEquals(1L,user.getId());
        assertEquals("xyz",user.getName());
        assertEquals("xyz@gmail.com",user.getEmail());
        assertEquals("xyz@123",user.getPassword());
        assertEquals("ROLE_USER",user.getRole());
    }

    @Test
    void testUserId()
    {
        User user = new User();

        user.setId(1L);
        assertEquals(1L,user.getId());

    }


}

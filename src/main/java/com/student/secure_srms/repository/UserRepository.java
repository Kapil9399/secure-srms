package com.student.secure_srms.repository;

import com.student.secure_srms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


    public User findByName(String name);
}

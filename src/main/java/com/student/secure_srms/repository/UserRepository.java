package com.student.secure_srms.repository;

import com.student.secure_srms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {


     Optional<User> findByName(String name);
}

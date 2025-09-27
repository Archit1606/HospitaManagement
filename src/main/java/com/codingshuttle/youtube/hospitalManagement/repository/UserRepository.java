package com.codingshuttle.youtube.hospitalManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codingshuttle.youtube.hospitalManagement.entity.User;  // 👈 apna entity import karo

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

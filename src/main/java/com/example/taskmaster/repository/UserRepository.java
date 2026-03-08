package com.example.taskmaster.repository;

import com.example.taskmaster.enitity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);
//    Boolean existByEmail(String email);
    Boolean existsByEmail(String email);

}

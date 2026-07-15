package com.lucasmoraes.carepawsapi.repository;

import com.lucasmoraes.carepawsapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByEmail(String email);
}

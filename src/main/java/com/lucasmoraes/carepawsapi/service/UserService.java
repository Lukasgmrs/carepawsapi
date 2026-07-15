package com.lucasmoraes.carepawsapi.service;

import com.lucasmoraes.carepawsapi.dto.UserDTO;
import com.lucasmoraes.carepawsapi.mapper.UserMapper;
import com.lucasmoraes.carepawsapi.model.User;
import com.lucasmoraes.carepawsapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;

    public void save(UserDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = mapper.toEntity(dto);

        user.setPassword(encoder.encode(dto.password()));

        repository.save(user);
    }
}

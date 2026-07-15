package com.lucasmoraes.carepawsapi.controller;

import com.lucasmoraes.carepawsapi.dto.UserDTO;
import com.lucasmoraes.carepawsapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody UserDTO dto) {
        userService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

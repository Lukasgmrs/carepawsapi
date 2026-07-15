package com.lucasmoraes.carepawsapi.dto;

public record UserDTO(
        String name,
        String email,
        String password,
        String phone
) {
}

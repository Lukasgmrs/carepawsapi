package com.lucasmoraes.carepawsapi.mapper;

import com.lucasmoraes.carepawsapi.dto.UserDTO;
import com.lucasmoraes.carepawsapi.model.User;
import com.lucasmoraes.carepawsapi.model.enums.UserRoles;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setPhone(dto.phone());

        user.setRole(UserRoles.CLIENT);

        return user;
    }
}

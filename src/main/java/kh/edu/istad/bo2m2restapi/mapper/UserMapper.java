package kh.edu.istad.bo2m2restapi.mapper;


import kh.edu.istad.b02m2restapi.model.User;
import kh.edu.istad.b02m2restapi.dto.UserResponse;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Source: User entity
    // Target: UserResponse DTO
    UserResponse mapUserToResponse(User user);

}
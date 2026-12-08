package kh.edu.istad.bo2m2restapi.mapper;

import kh.edu.istad.bo2m2restapi.dio.UserResponse;
import kh.edu.istad.bo2m2restapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Source: User entity
    // Target: UserResponse DTO
    UserResponse mapUserToResponse(User user);

}
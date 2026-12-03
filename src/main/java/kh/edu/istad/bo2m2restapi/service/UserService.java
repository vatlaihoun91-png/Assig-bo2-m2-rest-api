package kh.edu.istad.bo2m2restapi.service;

import kh.edu.istad.bo2m2restapi.dio.UserCreateRequest;
import kh.edu.istad.bo2m2restapi.dio.UserResponse;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // Create User
    UserResponse create(UserCreateRequest request);

    // Get all users with pagination
    Page<UserResponse> getAllWithPaging(
            int pageNumber,
            int pageSize
    );

    // Get all users
    List<UserResponse> getAll();

    // Get user by ID
    UserResponse getById(UUID id);

    // Delete user
    void delete(UUID id);
}
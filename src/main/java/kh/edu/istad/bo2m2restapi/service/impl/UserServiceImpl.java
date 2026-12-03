package kh.edu.istad.bo2m2restapi.service.Impl;


import kh.edu.istad.bo2m2restapi.dio.UserCreateRequest;
import kh.edu.istad.bo2m2restapi.repository.UserRepository;
import kh.edu.istad.bo2m2restapi.dio.UserResponse;
import kh.edu.istad.bo2m2restapi.mapper.UserMapper;
import kh.edu.istad.bo2m2restapi.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    @Override
    public UserResponse create(UserCreateRequest request) {
        return null;
    }

    @Override
    public void delete(UUID id) {

    }

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Get all users with pagination
    @Override
    public Page<UserResponse> getAllWithPaging(
            int pageNumber,
            int pageSize) {

        Pageable pageable =
                PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToResponse);
    }

    // Get all users
    @Override
    public List<UserResponse> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToResponse)
                .toList();
    }

    // Get user by ID
    @Override
    public UserResponse getById(UUID id) {

        return userRepository.findById(id)
                .map(userMapper::mapUserToResponse)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User Not Found"
                        )
                );
    }
}
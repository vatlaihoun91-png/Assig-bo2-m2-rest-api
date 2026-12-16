package kh.edu.istad.bo2m2restapi.service.Impl;



import kh.edu.istad.bo2m2restapi.dio.UserResponse;
import org.springframework.data.domain.Page;


import java.util.List;
import java.util.UUID;

public interface UserSevice {

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
}

package kh.edu.istad.bo2m2restapi.dio;

public record UserCreateRequest(
        String name,
        String username,
        String password,
        Boolean isActive
) {
}
package kh.edu.istad.bo2m2restapi.dio;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}

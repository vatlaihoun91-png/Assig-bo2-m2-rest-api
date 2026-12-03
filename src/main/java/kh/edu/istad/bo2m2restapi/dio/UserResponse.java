package kh.edu.istad.bo2m2restapi.dio;

import java.util.UUID;


public record UserResponse(
        String name,
        UUID id,
        Boolean isActive
) {
}
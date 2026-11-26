package kh.edu.istad.bo2m2restapi.dio;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        Boolean isActive
) {
}

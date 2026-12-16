package kh.edu.istad.bo2m2restapi.dio;

import java.math.BigDecimal;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable,
        Integer categoryId,
        String categoryName
) {
}

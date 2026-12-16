package kh.edu.istad.bo2m2restapi.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestErrorResponse<T> {
    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private T details;
}
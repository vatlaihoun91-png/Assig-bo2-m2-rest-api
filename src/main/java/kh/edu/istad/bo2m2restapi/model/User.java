package kh.edu.istad.bo2m2restapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class User {
    private UUID id;
    private String name;
    private String username;
    private String password;
    private String isActive;

}

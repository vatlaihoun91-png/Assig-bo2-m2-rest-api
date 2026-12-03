package kh.edu.istad.bo2m2restapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.bo2m2restapi.model.User;
import kh.edu.istad.bo2m2restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {

    private final UserRepository userRepository;

    @PostConstruct
    void init() {

        log.info("Initializing user data...");

        if (userRepository.count() == 0) {

            User user1 = new User();
            user1.setName("Administrator");
            user1.setUsername("admin");
            user1.setPassword("12345");
            user1.setIsActive(true);

            User user2 = new User();
            user2.setName("John");
            user2.setUsername("john");
            user2.setPassword("12345");
            user2.setIsActive(true);

            User user3 = new User();
            user3.setName("Mary");
            user3.setUsername("mary");
            user3.setPassword("12345");
            user3.setIsActive(true);

            userRepository.saveAll(
                    List.of(user1, user2, user3)
            );

            log.info("User data initialized successfully!");

        } else {
            log.info("User data already exists!");
        }
    }
}
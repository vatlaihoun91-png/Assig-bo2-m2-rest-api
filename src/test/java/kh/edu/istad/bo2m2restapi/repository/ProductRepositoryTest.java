package kh.edu.istad.bo2m2restapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test // This is a unit test for the findAvailableProducts
    void testFindAvailableProducts(){
        
    }
}

package kh.edu.istad.bo2m2restapi.repository;

import kh.edu.istad.bo2m2restapi.model.Category;
import org.junit.jupiter.api.Test;
import org.snakeyaml.engine.v2.tokens.Token;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories(){
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.DESC,"id","name");
        List<Category> categories = categoryRepository.filterCantegories(name, sort);
        categories.forEach(category -> {
            ID.println("Category found:" + category.getId() + " - " + category.getName());

        });
    }
}

package kh.edu.istad.bo2m2restapi.repository;

import kh.edu.istad.bo2m2restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {
}
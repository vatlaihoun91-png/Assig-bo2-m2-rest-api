package kh.edu.istad.bo2m2restapi.service;

import kh.edu.istad.bo2m2restapi.dio.CategoryCreateRequest;
import kh.edu.istad.bo2m2restapi.dio.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    CategoryResponse updateById(Integer id, CategoryCreateRequest categoryCreateRequest);

    void deleteById(Integer id);
}
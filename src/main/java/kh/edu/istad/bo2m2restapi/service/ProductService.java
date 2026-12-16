package kh.edu.istad.bo2m2restapi.service;


import kh.edu.istad.bo2m2restapi.dio.ProductCreateRequest;
import kh.edu.istad.bo2m2restapi.dio.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAll();

    ProductResponse getById(Integer id);

    ProductResponse create(ProductCreateRequest productCreateRequest);

    ProductResponse updateById(Integer id, ProductCreateRequest productCreateRequest);

    void deleteById(Integer id);

    List<ProductResponse> getByCategoryId(Integer categoryId);
}

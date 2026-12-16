package kh.edu.istad.ecommerce.service;

import kh.edu.istad.ecommerce.dto.ProductAddDto;
import kh.edu.istad.ecommerce.dto.ProductDto;
import kh.edu.istad.ecommerce.dto.ProductUpdateDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductDto addNew(ProductAddDto productAddDto);

    ProductDto updateById(UUID id, ProductUpdateDto productUpdateDto);

    void deleteById(UUID id);

    ProductDto getById(UUID id);

    List<ProductDto> getAll();
}

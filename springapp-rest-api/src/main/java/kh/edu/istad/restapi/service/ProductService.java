package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.ProductAddDto;
import kh.edu.istad.restapi.dto.ProductDto;
import kh.edu.istad.restapi.dto.ProductUpdateDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductDto addNew(ProductAddDto productAddDto);

    ProductDto updateById(UUID id, ProductUpdateDto productUpdateDto);

    void deleteById(UUID id);

    ProductDto getById(UUID id);

    List<ProductDto> getAll();
}

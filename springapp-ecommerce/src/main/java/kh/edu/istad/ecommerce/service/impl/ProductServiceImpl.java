package kh.edu.istad.ecommerce.service.impl;

import kh.edu.istad.ecommerce.dto.ProductAddDto;
import kh.edu.istad.ecommerce.dto.ProductDto;
import kh.edu.istad.ecommerce.dto.ProductUpdateDto;
import kh.edu.istad.ecommerce.dto.UserDto;
import kh.edu.istad.ecommerce.mapper.ProductMapper;
import kh.edu.istad.ecommerce.model.Product;
import kh.edu.istad.ecommerce.repository.ProductRepository;
import kh.edu.istad.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductDto addNew(ProductAddDto productAddDto) {
        if (productRepository.existsBySkuCode(productAddDto.skuCode())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product SKU already exists");
        }

        Product product = productMapper.productAddDtoToProduct(productAddDto);
        return productMapper.productToProductDto(productRepository.save(product));
    }

    @Override
    public ProductDto updateById(UUID id, ProductUpdateDto productUpdateDto) {
        Product product = getProductOrThrow(id);
        if (productRepository.existsBySkuCodeAndIdNot(productUpdateDto.skuCode(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product SKU already exists");
        }

        productMapper.updateProductFromDto(productUpdateDto, product);
        return productMapper.productToProductDto(productRepository.save(product));
    }

    @Override
    public void deleteById(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDto getById(UUID id) {
        return productMapper.productToProductDto(getProductOrThrow(id));
    }

    @Override
    public List<ProductDto> getAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::productToProductDto)
                .toList();
    }

    // helper method
    private Product getProductOrThrow(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));
    }
}

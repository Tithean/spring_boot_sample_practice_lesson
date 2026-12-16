package kh.edu.istad.ecommerce.controller;

import kh.edu.istad.ecommerce.dto.ProductAddDto;
import kh.edu.istad.ecommerce.dto.ProductDto;
import kh.edu.istad.ecommerce.dto.ProductUpdateDto;
import kh.edu.istad.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductDto addNew(@RequestBody ProductAddDto productAddDto) {
        return productService.addNew(productAddDto);
    }

    @PutMapping("/{id}")
    public ProductDto updateById(@PathVariable UUID id,
                                 @RequestBody ProductUpdateDto productUpdateDto) {
        return productService.updateById(id, productUpdateDto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        productService.deleteById(id);
    }

    @GetMapping("/{id}")
    public ProductDto getById(@PathVariable UUID id) {
        return productService.getById(id);
    }

    @GetMapping
    public List<ProductDto> getAll() {
        return productService.getAll();
    }
}

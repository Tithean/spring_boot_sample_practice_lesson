package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.ecommerce.dto.ProductAddDto;
import kh.edu.istad.ecommerce.dto.ProductDto;
import kh.edu.istad.ecommerce.dto.ProductUpdateDto;
import kh.edu.istad.ecommerce.mapper.ProductMapper;
import kh.edu.istad.ecommerce.model.Product;
import kh.edu.istad.ecommerce.repository.ProductRepository;
import kh.edu.istad.ecommerce.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void addNewReturnsSavedProduct() {
        ProductAddDto addDto = new ProductAddDto("SKU-1", "Product", "Description", BigDecimal.TEN, 5, true);
        Product product = new Product();
        ProductDto expected = new ProductDto(UUID.randomUUID(), "SKU-1", "Product", "Description", BigDecimal.TEN, 5, true);

        when(productRepository.existsBySkuCode("SKU-1")).thenReturn(false);
        when(productMapper.productAddDtoToProduct(addDto)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.productToProductDto(product)).thenReturn(expected);

        assertEquals(expected, productService.addNew(addDto));

        verify(productRepository).save(product);
    }

    @Test
    void addNewRejectsDuplicateSku() {
        ProductAddDto addDto = new ProductAddDto("SKU-1", "Product", "Description", BigDecimal.TEN, 5, true);
        when(productRepository.existsBySkuCode("SKU-1")).thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> productService.addNew(addDto)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verifyNoInteractions(productMapper);
    }

    @Test
    void getByIdReturnsProduct() {
        UUID id = UUID.randomUUID();
        Product product = new Product();
        ProductDto expected = new ProductDto(id, "SKU-1", "Product", "Description", BigDecimal.TEN, 5, true);
        when(productRepository.findById(id)).thenReturn(Optional.of(product));
        when(productMapper.productToProductDto(product)).thenReturn(expected);

        assertEquals(expected, productService.getById(id));
    }

    @Test
    void getByIdReturnsNotFoundWhenProductDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(productRepository.findById(id)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> productService.getById(id)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void updateByIdUpdatesAndReturnsProduct() {
        UUID id = UUID.randomUUID();
        ProductUpdateDto updateDto = new ProductUpdateDto("SKU-2", "Updated", "Description", BigDecimal.ONE, 10, false);
        Product product = new Product();
        ProductDto expected = new ProductDto(id, "SKU-2", "Updated", "Description", BigDecimal.ONE, 10, false);
        when(productRepository.findById(id)).thenReturn(Optional.of(product));
        when(productRepository.existsBySkuCodeAndIdNot("SKU-2", id)).thenReturn(false);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.productToProductDto(product)).thenReturn(expected);

        assertEquals(expected, productService.updateById(id, updateDto));

        verify(productMapper).updateProductFromDto(updateDto, product);
        verify(productRepository).save(product);
    }

    @Test
    void deleteByIdRejectsMissingProduct() {
        UUID id = UUID.randomUUID();
        when(productRepository.existsById(id)).thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> productService.deleteById(id)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
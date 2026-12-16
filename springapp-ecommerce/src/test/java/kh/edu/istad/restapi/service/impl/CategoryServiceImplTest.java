package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;
import kh.edu.istad.ecommerce.mapper.CategoryMapper;
import kh.edu.istad.ecommerce.model.Category;
import kh.edu.istad.ecommerce.repository.CategoryRepository;
import kh.edu.istad.ecommerce.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    void addNewReturnsSavedCategory() {
        CategoryAddDto addDto = new CategoryAddDto("Books", "book-icon");
        Category category = new Category();
        CategoryDto expected = new CategoryDto(1, "Books", "book-icon");
        when(categoryRepository.existsByName("Books")).thenReturn(false);
        when(categoryMapper.categoryAddDtoToCategory(addDto)).thenReturn(category);
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.categoryToCategoryDto(category)).thenReturn(expected);

        assertEquals(expected, categoryService.addNew(addDto));
    }

    @Test
    void addNewRejectsDuplicateName() {
        CategoryAddDto addDto = new CategoryAddDto("Books", "book-icon");
        when(categoryRepository.existsByName("Books")).thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> categoryService.addNew(addDto)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verifyNoInteractions(categoryMapper);
    }

    @Test
    void getByIdReturnsNotFoundWhenCategoryDoesNotExist() {
        when(categoryRepository.findById(1)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> categoryService.getById(1)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void updateByIdUpdatesAndReturnsCategory() {
        CategoryUpdateDto updateDto = new CategoryUpdateDto("Updated", "updated-icon");
        Category category = new Category();
        CategoryDto expected = new CategoryDto(1, "Updated", "updated-icon");
        when(categoryRepository.findById(1)).thenReturn(Optional.of(category));
        when(categoryRepository.existsByNameAndIdNot("Updated", 1)).thenReturn(false);
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.categoryToCategoryDto(category)).thenReturn(expected);

        assertEquals(expected, categoryService.updateById(1, updateDto));

        verify(categoryMapper).updateCategoryFromDto(updateDto, category);
        verify(categoryRepository).save(category);
    }

    @Test
    void deleteByIdRejectsMissingCategory() {
        when(categoryRepository.existsById(1)).thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> categoryService.deleteById(1)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
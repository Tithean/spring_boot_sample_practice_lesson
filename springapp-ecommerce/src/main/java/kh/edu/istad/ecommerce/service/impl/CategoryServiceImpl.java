package kh.edu.istad.ecommerce.service.impl;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;
import kh.edu.istad.ecommerce.mapper.CategoryMapper;
import kh.edu.istad.ecommerce.model.Category;
import kh.edu.istad.ecommerce.repository.CategoryRepository;
import kh.edu.istad.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryDto addNew(CategoryAddDto categoryAddDto) {
        if (categoryRepository.existsByName(categoryAddDto.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists");
        }

        Category category = categoryMapper.categoryAddDtoToCategory(categoryAddDto);
        return categoryMapper.categoryToCategoryDto(categoryRepository.save(category));
    }

    @Override
    public CategoryDto updateById(Integer id, CategoryUpdateDto categoryUpdateDto) {
        Category category = getCategoryOrThrow(id);
        if (categoryRepository.existsByNameAndIdNot(categoryUpdateDto.name(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists");
        }

        categoryMapper.updateCategoryFromDto(categoryUpdateDto, category);
        return categoryMapper.categoryToCategoryDto(categoryRepository.save(category));
    }

    @Override
    public void deleteById(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    public CategoryDto getById(Integer id) {
        return categoryMapper.categoryToCategoryDto(getCategoryOrThrow(id));
    }

    @Override
    public List<CategoryDto> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::categoryToCategoryDto)
                .toList();
    }

    private Category getCategoryOrThrow(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
    }
}
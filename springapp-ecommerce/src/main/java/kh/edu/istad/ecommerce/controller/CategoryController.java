package kh.edu.istad.ecommerce.controller;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;
import kh.edu.istad.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryDto addNew(@RequestBody CategoryAddDto categoryAddDto) {
        return categoryService.addNew(categoryAddDto);
    }

    @PutMapping("/{id}")
    public CategoryDto updateById(@PathVariable Integer id,
                                  @RequestBody CategoryUpdateDto categoryUpdateDto) {
        return categoryService.updateById(id, categoryUpdateDto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }

    @GetMapping("/{id}")
    public CategoryDto getById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @GetMapping
    public List<CategoryDto> getAll() {
        return categoryService.getAll();
    }
}
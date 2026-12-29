package FoodProject.categoryModule.service;

import FoodProject.categoryModule.api.CategoryApi;
import FoodProject.categoryModule.api.CategoryDto;
import FoodProject.categoryModule.dto.CategoryRequest;
import FoodProject.categoryModule.entity.Category;
import FoodProject.categoryModule.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryApi {
    @Autowired
    public CategoryRepository categoryRepository;

    private CategoryDto toDto(Category c){
        return CategoryDto.builder()
                .id(c.getId())
                .name(c.getName())
                .description(c.getDescription())
                .imageUrl(c.getImageUrl())
                .build();
    }
    @Override
    public CategoryDto addCategory(CategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category already exists");
        }
        Category category = new Category().builder()
                .name(request.getName())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .build();
              return toDto(categoryRepository.save(category));
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::toDto).toList();
    }
    @Override
    public CategoryDto getCategoryById(Long id) {
        return categoryRepository.findById(id).map(this::toDto).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found"));
    }
    @Override
    public CategoryDto updateCategory(Long id, CategoryRequest request) {
            Category category =  categoryRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found"));
            category.setName(request.getName());
            category.setDescription(request.getDescription());
            category.setImageUrl(request.getImageUrl());
            categoryRepository.save(category);
        return toDto(category);
    }
    @Override
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found");
        categoryRepository.deleteById(id);
    }
    @Override
    public boolean existsById(Long id) {
        return categoryRepository.existsById(id);

    }
}

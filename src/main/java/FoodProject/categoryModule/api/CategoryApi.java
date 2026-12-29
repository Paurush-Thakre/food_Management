package FoodProject.categoryModule.api;

import FoodProject.categoryModule.dto.CategoryRequest;
import java.util.List;
public interface CategoryApi {

    CategoryDto addCategory(CategoryRequest request);

    List<CategoryDto> getAllCategories();

    CategoryDto getCategoryById(Long id);

    CategoryDto updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);

    boolean existsById(Long id);   // Food module isse use karega
}
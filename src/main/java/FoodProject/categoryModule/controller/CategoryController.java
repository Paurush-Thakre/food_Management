package FoodProject.categoryModule.controller;

import FoodProject.categoryModule.api.CategoryApi;
import FoodProject.categoryModule.api.CategoryDto;
import FoodProject.categoryModule.dto.CategoryRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    public CategoryApi categoryService;

    @PostMapping
    public ResponseEntity<CategoryDto> addCategory(@Valid @RequestBody CategoryRequest req){
            CategoryDto categoryDto = categoryService.addCategory(req);
            return new ResponseEntity<>(categoryDto,HttpStatus.CREATED);
    }
    @GetMapping
    public List<CategoryDto> getAllCategories(){
        return categoryService.getAllCategories();
    }
    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id){
       return categoryService.getCategoryById(id);
    }
    @PutMapping("/{id}")
    public CategoryDto updateCategory(@PathVariable Long id,@Valid @RequestBody CategoryRequest req){
        return categoryService.updateCategory(id,req);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/exists")
    public boolean existsById(@PathVariable Long id){
        return categoryService.existsById(id);
    }
}

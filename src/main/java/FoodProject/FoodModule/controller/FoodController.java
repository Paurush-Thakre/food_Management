package FoodProject.FoodModule.controller;

import FoodProject.FoodModule.api.FoodApi;
import FoodProject.FoodModule.api.FoodDto;
import FoodProject.FoodModule.dto.FoodRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {
    @Autowired
    private FoodApi foodService;

    @GetMapping
    public List<FoodDto> getAllFoods(){
         return foodService.getAllFoods();
    }
    @GetMapping("/category/{categoryId}")
    public List<FoodDto> getFoodsByCategory(@PathVariable  Long categoryId){
          return foodService.getFoodsByCategory(categoryId);
    }
    @GetMapping("/{id}")
    public FoodDto getFoodById(@PathVariable Long id){
        return foodService.getFoodById(id);
    }
    //only admin access methods
    @PutMapping("/{id}")
    public FoodDto updateFood(@PathVariable  Long id,@Valid @RequestBody FoodRequest request){
          return foodService.updateFood(id,request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Long id){
        foodService.deleteFood(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping
    public ResponseEntity<FoodDto>  addFood(@Valid @RequestBody FoodRequest req){
        return new ResponseEntity<>(foodService.addFood(req), HttpStatus.CREATED);
    }
}

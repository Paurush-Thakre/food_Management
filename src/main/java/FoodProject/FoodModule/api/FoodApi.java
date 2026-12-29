package FoodProject.FoodModule.api;

import FoodProject.FoodModule.dto.FoodRequest;
import java.util.List;

public interface FoodApi {

    FoodDto addFood(FoodRequest request);

    List<FoodDto> getAllFoods();

    List<FoodDto> getFoodsByCategory(Long categoryId);

    FoodDto getFoodById(Long id);

    FoodDto updateFood(Long id, FoodRequest request);

    void deleteFood(Long id);
}
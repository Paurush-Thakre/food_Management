package FoodProject.FoodModule.service;

import FoodProject.FoodModule.api.FoodApi;
import FoodProject.FoodModule.api.FoodDto;
import FoodProject.FoodModule.dto.FoodRequest;
import FoodProject.FoodModule.entity.Food;
import FoodProject.FoodModule.repository.FoodRepository;

import FoodProject.categoryModule.api.CategoryApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class FoodServiceImpl implements FoodApi {
    @Autowired
    private FoodRepository foodRepository;
    @Autowired
    private CategoryApi categoryApi;

    private FoodDto toDto(Food f){
        return FoodDto.builder()
                .id(f.getId())
                .name(f.getName())
                .description(f.getDescription())
                .price(f.getPrice())
                .imageUrl(f.getImageUrl())
                .categoryId(f.getCategoryId())
                .available(f.isAvailable())
                .build();
    }
    public FoodDto addFood(FoodRequest request){
        if(!categoryApi.existsById(request.getCategoryId())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, request.getCategoryId() +" category id which you send is not present the cateogy database firstly add the category id ");
        }
            Food food = Food.builder()
                    .name(request.getName())
                    .description(request.getDescription())
                    .price(request.getPrice())
                    .imageUrl(request.getImageUrl())
                    .categoryId(request.getCategoryId())
                    .available(request.getAvailable() != null ? request.getAvailable() : true)
                    .build();
            return toDto(foodRepository.save(food));
    }

    public List<FoodDto> getAllFoods(){
            List<Food> foods = foodRepository.findAll();
            return foods.stream().map(this::toDto).toList();
    }

    public List<FoodDto> getFoodsByCategory(Long categoryId){
        List<Food> foods = foodRepository.findByCategoryId(categoryId);
        if(!foods.isEmpty()){
            return foods.stream().map(this::toDto).toList();
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"no foods found for category id: "+ categoryId);
    }
    public FoodDto getFoodById(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "no foods found for id: " + id));
        return toDto(food);
    }

    public FoodDto updateFood(Long id, FoodRequest request) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "food not found with id " + id));
        if (request.getCategoryId() != null) {
            if (!categoryApi.existsById(request.getCategoryId())) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found with id: " + request.getCategoryId());
            }
            food.setCategoryId(request.getCategoryId());
        }

        food.setName(request.getName());
        food.setPrice(request.getPrice());
        food.setDescription(request.getDescription());
        food.setImageUrl(request.getImageUrl());

        if(request.getAvailable() != null){
            food.setAvailable(request.getAvailable());
        }
           Food  updatedfood = foodRepository.save(food);
           return toDto(updatedfood);
        }
        public void deleteFood(Long id){
            foodRepository.findById(id).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"id for this food not found"));

            foodRepository.deleteById(id);
        }
}

package FoodProject.categoryModule.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class CategoryRequest {

    @NotBlank(message = "category is required")
    private String name;
    private String description;
    private String imageUrl;
}


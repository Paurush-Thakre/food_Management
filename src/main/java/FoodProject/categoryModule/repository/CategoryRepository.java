package FoodProject.categoryModule.repository;

import FoodProject.categoryModule.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {

     boolean existsByName(String name);
}

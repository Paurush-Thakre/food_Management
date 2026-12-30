package FoodProject.FoodModule.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "foods")
@Builder
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String name;

    private String description;

    @Column(nullable = false)
    private BigDecimal price;
    private String imageUrl;

    @Column(nullable = false)
    private Long categoryId;

    @Builder.Default
    private boolean available = true;
}

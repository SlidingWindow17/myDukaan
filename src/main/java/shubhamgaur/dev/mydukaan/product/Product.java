package shubhamgaur.dev.mydukaan.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import shubhamgaur.dev.mydukaan.category.Category;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // MySQL AUTO_INCREMENT
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)   // many products -> one category
    @JoinColumn(name = "category_id", nullable = false)    // the foreign key column
    private Category category;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, precision = 12, scale = 2)   // matches DECIMAL(12, 2)
    private BigDecimal price;

    @Column(nullable = false)
    private boolean active = true;                         // matches DEFAULT TRUE
}
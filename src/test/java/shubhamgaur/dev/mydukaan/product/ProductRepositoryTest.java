package shubhamgaur.dev.mydukaan.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;
import shubhamgaur.dev.mydukaan.category.Category;
import shubhamgaur.dev.mydukaan.category.CategoryRepository;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class ProductRepositoryTest {

    @Container
    @ServiceConnection
    static MySQLContainer mysql = new MySQLContainer("mysql:8.4");

    @Autowired
    ProductRepository productRepository;
    @Autowired
    CategoryRepository categoryRepository;

    @Test
    void findByActiveTrue_returnsOnlyActiveProducts_inPages() {
        // Arrange: 3 active products and 1 hidden one
        Category shoes = saveCategory("Shoes");
        saveProduct("A", shoes, true);
        saveProduct("B", shoes, true);
        saveProduct("C", shoes, true);
        saveProduct("Hidden", shoes, false);

        // Act: ask for page 0 with 2 items per page
        Page<Product> page = productRepository.findByActiveTrue(PageRequest.of(0, 2));

        // Assert
        assertThat(page.getContent()).hasSize(2);      // this page holds 2 items
        assertThat(page.getTotalElements()).isEqualTo(3);   // 3 active products exist in total
        assertThat(page.getTotalPages()).isEqualTo(2);      // so there are 2 pages
    }

    private Category saveCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return categoryRepository.save(category);
    }

    private Product saveProduct(String name, Category category, boolean active) {
        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setPrice(new BigDecimal("100.00"));
        product.setActive(active);
        return productRepository.save(product);
    }
}
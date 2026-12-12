package shubhamgaur.dev.mydukaan.category;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
// IDE import needed for: DataJpaTest, AutoConfigureTestDatabase, Replace
// static import: org.assertj.core.api.Assertions.assertThat

@DataJpaTest                                              // start only the database part of Spring
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)        // use our real MySQL, not a fake H2
@Testcontainers                                           // JUnit starts and stops the container
class CategoryRepositoryTest {

    @Container
    @ServiceConnection                                    // Spring connects to this container automatically
    static MySQLContainer mysql = new MySQLContainer("mysql:8.4");

    @Autowired
    CategoryRepository categoryRepository;

    @Test
    void existsByName_returnsTrue_onlyWhenNameIsSaved() {
        // Arrange: save one category
        Category category = new Category();
        category.setName("Shoes");
        categoryRepository.save(category);

        // Act + Assert
        assertThat(categoryRepository.existsByName("Shoes")).isTrue();
        assertThat(categoryRepository.existsByName("Books")).isFalse();
    }
}
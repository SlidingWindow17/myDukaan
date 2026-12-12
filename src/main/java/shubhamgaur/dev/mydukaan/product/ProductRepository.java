package shubhamgaur.dev.mydukaan.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @EntityGraph(attributePaths = "category")
    Page<Product> findByActiveTrue(Pageable page);

    @EntityGraph(attributePaths = "category")
    Page<Product> findByActiveTrueAndCategoryId(Long categoryId, Pageable pageable);

}

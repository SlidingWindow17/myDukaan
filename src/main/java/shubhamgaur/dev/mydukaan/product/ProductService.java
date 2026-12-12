package shubhamgaur.dev.mydukaan.product;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shubhamgaur.dev.mydukaan.category.Category;
import shubhamgaur.dev.mydukaan.category.CategoryService;
import shubhamgaur.dev.mydukaan.common.exception.ResourceNotFoundException;
import shubhamgaur.dev.mydukaan.product.dto.ProductRequest;
import shubhamgaur.dev.mydukaan.product.dto.ProductResponse;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final  ProductRepository productRepository;
    private final CategoryService categoryService;

    @Transactional
    public ProductResponse create(ProductRequest request){
        Category category = categoryService.getCategoryOrThrow(request.categoryId());
        Product newProduct = new Product();
        newProduct.setName(request.name());
        newProduct.setPrice(request.price());
        newProduct.setCategory(category);

        Product saved = productRepository.save(newProduct);
        return ProductResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        return ProductResponse.from(product);
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> list(Long categoryId, Pageable pageable) {
        Page<Product> page = (categoryId == null)
                ? productRepository.findByActiveTrue(pageable)
                : productRepository.findByActiveTrueAndCategoryId(categoryId, pageable);
        return page.map(ProductResponse::from);
    }


}

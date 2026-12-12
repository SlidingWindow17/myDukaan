package shubhamgaur.dev.mydukaan.category;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shubhamgaur.dev.mydukaan.category.dto.CategoryRequest;
import shubhamgaur.dev.mydukaan.category.dto.CategoryResponse;
import shubhamgaur.dev.mydukaan.common.exception.DuplicateResourceException;
import shubhamgaur.dev.mydukaan.common.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repo;

    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        if (repo.existsByName(request.name())) {
            throw new DuplicateResourceException("Category already exists: " + request.name());
        }
        Category category = new Category();
        category.setName(request.name());

        Category saved = repo.save(category);
        return CategoryResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll() {
        List<Category> categories = repo.findAll();
        List<CategoryResponse> result = new ArrayList<>();
        for(Category category:categories){
            CategoryResponse resp = new CategoryResponse(category.getId(), category.getName());
            result.add(resp);
        }
        return  result;
    }

    @Transactional(readOnly = true)
    public Category getCategoryOrThrow(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }

}
package shubhamgaur.dev.mydukaan.category.dto;

import shubhamgaur.dev.mydukaan.category.Category;

public record CategoryResponse(Long id, String name) {

    public static CategoryResponse from(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}
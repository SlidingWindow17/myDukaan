package shubhamgaur.dev.mydukaan.product.dto;

import shubhamgaur.dev.mydukaan.product.Product;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        boolean active,
        Long categoryId,
        String categoryName
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.isActive(),
                product.getCategory().getId(),
                product.getCategory().getName());
    }
}
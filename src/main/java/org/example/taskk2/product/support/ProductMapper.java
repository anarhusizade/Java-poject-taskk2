package org.example.taskk2.product.support;

import org.example.taskk2.product.api.request.ProductRequest;
import org.example.taskk2.product.api.request.UpdateProductRequest;
import org.example.taskk2.product.api.response.ProductResponse;
import org.example.taskk2.product.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        return new Product(request.getName());
    }

    public void updateEntity(Product product, UpdateProductRequest request) {
        product.setName(request.getName());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}

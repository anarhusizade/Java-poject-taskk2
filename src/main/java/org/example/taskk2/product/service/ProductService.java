package org.example.taskk2.product.service;

import org.example.taskk2.product.api.request.ProductRequest;
import org.example.taskk2.product.api.request.UpdateProductRequest;
import org.example.taskk2.product.api.response.ProductResponse;
import org.example.taskk2.product.domain.Product;
import org.example.taskk2.product.repository.ProductRepository;
import org.example.taskk2.product.support.ProductExceptionSupplier;
import org.example.taskk2.product.support.ProductMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = productMapper.toEntity(request);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponse(savedProduct);
    }

    public ProductResponse find(Long id) {
        Product product = findProduct(id);
        return productMapper.toResponse(product);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = findProduct(id);
        productMapper.updateEntity(product, request);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponse(savedProduct);
    }

    public void delete(Long id) {
        Product product = findProduct(id);
        productRepository.delete(product);
    }

    private Product findProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.notFound(id));
    }
}

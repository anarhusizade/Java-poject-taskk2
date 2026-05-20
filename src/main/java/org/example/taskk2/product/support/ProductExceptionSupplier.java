package org.example.taskk2.product.support;

import org.example.taskk2.product.support.exception.ProductNotFoundException;

import java.util.function.Supplier;

public class ProductExceptionSupplier {

    public static Supplier<ProductNotFoundException> notFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}

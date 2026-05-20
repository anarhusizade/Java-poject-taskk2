package org.example.taskk2.product.api.request;

public class UpdateProductRequest {

    private String name;

    public UpdateProductRequest() {
    }

    public UpdateProductRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

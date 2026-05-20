package org.example.taskk2;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "Task 2 Products API",
        version = "1.0",
        description = "Simple Spring REST API for products"
))
public class Taskk2Application {

    public static void main(String[] args) {
        SpringApplication.run(Taskk2Application.class, args);
    }

}

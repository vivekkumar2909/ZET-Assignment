package com.example.demo;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// =====================
// MAIN APPLICATION
// =====================
@SpringBootApplication
public class ThirdQuestion {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

// =====================
// ENTITY
// =====================
@Entity
class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

// =====================
// REPOSITORY
// =====================
interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository already provides: findAllById(Iterable<ID>)
}

// =====================
// CONTROLLER
// =====================
@RestController
@RequestMapping("/products")
class ProductController {

    private final ProductRepository repository;

    ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // API: Fetch multiple records using list of IDs
    @PostMapping("/by-ids")
    public List<Product> getProductsByIds(@RequestBody List<Long> ids) {
        return repository.findAllById(ids); // single DB query (IN clause)
    }
}

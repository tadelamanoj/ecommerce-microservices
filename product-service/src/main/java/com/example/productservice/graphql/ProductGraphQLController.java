package com.example.productservice.graphql;

import com.example.productservice.model.Product;
import com.example.productservice.service.ProductService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class ProductGraphQLController {
    private final ProductService service;

    public ProductGraphQLController(ProductService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Product> products() {
        return service.findAll();
    }

    @QueryMapping
    public Product product(@Argument Long id) {
        return service.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Product> searchProducts(@Argument String query) {
        return service.search(query);
    }
}

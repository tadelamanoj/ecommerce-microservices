package com.example.productservice.service;

import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import com.example.productservice.es.ProductSearchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final ProductSearchRepository searchRepo;

    public ProductService(ProductRepository repo, ProductSearchRepository searchRepo) {
        this.repo = repo;
        this.searchRepo = searchRepo;
    }

    public List<Product> findAll() {
        return repo.findAll();
    }

    public Optional<Product> findById(Long id) {
        return repo.findById(id);
    }

    public Product save(Product p) {
        Product saved = repo.save(p);
        try {
            searchRepo.save(saved);
        } catch (Exception ex) {
            System.err.println("Failed to index product in ES: " + ex.getMessage());
        }
        return saved;
    }

//    public List<Product> search(String query) {
//        return searchRepo.findByNameContainingOrDescriptionContaining(query, query);
//    }

    public List<Product> search(String query) {
        return repo.findByNameContainingIgnoreCase(query);
    }
}

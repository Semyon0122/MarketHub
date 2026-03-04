package com.market.service;

import com.market.domain.Product;
import com.market.domain.UserProfile;
import com.market.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public void deleteProductById(UUID id) {
        productRepository.deleteById(id);
    }

    public Optional<Product> findProductById(UUID id) {
        return productRepository.findById(id);
    }

    public List<Product> findTop50ByOrderByCreatedAtDesc() {
        return productRepository.findTop50ByOrderByCreatedAtDesc();
    }

    public List<Product> findAllByUser(UserProfile user) {
        return productRepository.findAllByUser(user);
    }
}

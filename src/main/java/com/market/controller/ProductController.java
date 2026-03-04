package com.market.controller;

import com.market.domain.Product;
import com.market.domain.UserProfile;
import com.market.security.UserDetailsImpl;
import com.market.service.ProductService;
import com.market.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class ProductController {
    private final ProductService productService;
    private final UserService userService;

    @Autowired
    public ProductController(ProductService productService, UserService userService) {
        this.userService = userService;
        this.productService = productService;
    }

    @GetMapping(value = "/product/{id}")
    public ResponseEntity<Object> getProduct(@PathVariable("id") UUID id) {
        return new ResponseEntity<>(productService.findProductById(id), HttpStatus.OK);
    }

    @GetMapping(value = "/profile/posted_products")
    public ResponseEntity<Object> getAllProductsPostedByUser(
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        UserProfile user = userService.findUserByEmail(userDetails.getEmail());
        return new ResponseEntity<>(productService.findAllByUser(user), HttpStatus.OK);
    }

    @GetMapping(value = "/feed")
    public ResponseEntity<Object> getFeedOfProducts() {
        return new ResponseEntity<>(productService.findTop50ByOrderByCreatedAtDesc(), HttpStatus.OK);
    }

    @PostMapping(value = "/product")
    public ResponseEntity<Object> postProduct(
            @RequestBody Product newProduct,
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        UserProfile user = userService.findUserByEmail(userDetails.getEmail());
        newProduct.setUser(user);

        newProduct.setProductId(null);
        productService.saveProduct(newProduct);
        return new ResponseEntity<>("post is successful", HttpStatus.OK);
    }

    @DeleteMapping(value = "/product/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable("id") UUID id) {
        productService.deleteProductById(id);
        return new ResponseEntity<>("delete is successful", HttpStatus.OK);
    }

    @PutMapping(value = "/product/{id}")
    public ResponseEntity<Object> putProduct(@PathVariable("id") UUID id, @RequestBody Product product) {
        productService.deleteProductById(id);
        product.setProductId(id);
        productService.saveProduct(product);
        return new ResponseEntity<>("put is successful", HttpStatus.OK);
    }
}
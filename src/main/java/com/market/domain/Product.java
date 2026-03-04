package com.market.domain;


import com.market.domain.enums.CategoryProduct;
import com.market.domain.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @UuidGenerator
    @Column(name = "product_id", nullable = false)
    public UUID productId; //article

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    public UserProfile user;

    @Column(name = "title")
    public String title;

    @Column(name = "description")
    public String description;

    @Column(name = "category")
    public CategoryProduct category;

    @Column(name = "product_status")
    public ProductStatus productStatus = ProductStatus.PUBLISHED;

    @Column(name = "price")
    public Double price;

    @Column(name = "reviews_sum")
    public Double reviewsSum = 0.0;

    @Column(name = "reviews_count")
    public Long reviewsCount = 0L;

    @Column(name = "verified_purchase")
    public Long verifiedPurchase = 0L; // товаров куплено

    @Column(name = "created_at")
    public Long createdAt = System.currentTimeMillis() / 1000;

    @Column(name = "updated_at")
    public Long updatedAt = System.currentTimeMillis() / 1000;
}

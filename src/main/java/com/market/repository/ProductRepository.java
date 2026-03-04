package com.market.repository;

import com.market.domain.Product;
import com.market.domain.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findTop50ByOrderByCreatedAtDesc();

    @Modifying
    @Transactional
    @Query("UPDATE Product p " +
            "SET p.reviewsCount = p.reviewsCount + 1, " +
            "    p.reviewsSum = p.reviewsSum + :rating " +
            "WHERE p.id = :productId")
    void updateAverageRating(@Param("productId") UUID productId, @Param("rating") Double rating);

    List<Product> findAllByUser(UserProfile user);
}
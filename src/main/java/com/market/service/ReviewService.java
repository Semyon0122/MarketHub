package com.market.service;

import com.market.domain.Review;
import com.market.repository.ProductRepository;
import com.market.repository.ReviewRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    public void saveReview(Review review) {
        reviewRepository.save(review);
        productRepository.updateAverageRating(review.getProduct().getProductId(), review.getRating());
    }

    public void deleteReviewById(Long id) {
        reviewRepository.deleteById(id);
    }

    public Optional<Review> findReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    public List<Review> findAllByProductId(UUID productId) {
        return reviewRepository.findAllByProduct_ProductId(productId);
    }
}

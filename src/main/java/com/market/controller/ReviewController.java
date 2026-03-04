package com.market.controller;

import com.market.domain.Review;
import com.market.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class ReviewController {
    private final ReviewService reviewService;

    @Autowired
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping(value = "/product/{product_id}/review/{id}")
    public ResponseEntity<Object> getReview(@PathVariable("id") Long id) {
        return new ResponseEntity<>(reviewService.findReviewById(id), HttpStatus.OK);
    }

    @GetMapping(value = "/product/{product_id}/reviews")
    public ResponseEntity<Object> getAllReviews(@PathVariable("product_id") UUID productId) {
        return new ResponseEntity<>(reviewService.findAllByProductId(productId), HttpStatus.OK);
    }

    @PostMapping(value = "/product/{product_id}/review")
    public ResponseEntity<Object> postReview(@RequestBody Review newReview) {
        newReview.setReviewId(null);
        reviewService.saveReview(newReview);
        return new ResponseEntity<>("post is successful", HttpStatus.OK);
    }

    @DeleteMapping(value = "/product/{product_id}/review/{id}")
    public ResponseEntity<Object> deleteReview(@PathVariable("id") Long id) {
        reviewService.deleteReviewById(id);
        return new ResponseEntity<>("delete is successful", HttpStatus.OK);
    }

    @PutMapping(value = "/product/{product_id}/review/{id}")
    public ResponseEntity<Object> putReview(@PathVariable("id") Long id, @RequestBody Review review) {
        reviewService.deleteReviewById(id);
        review.setReviewId(id);
        reviewService.saveReview(review);
        return new ResponseEntity<>("put is successful", HttpStatus.OK);
    }
}
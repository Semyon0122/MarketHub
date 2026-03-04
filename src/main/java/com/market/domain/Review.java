package com.market.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @Column(name = "review_id", nullable = false)
    public Long reviewId;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    public UserProfile user;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    public Product product;

    @Column(name = "advantages")
    public String advantages;

    @Column(name = "defects")
    public String defects;

    @Column(name = "comment")
    public String comment;

    @Column(name = "rating")
    public Double rating;

    @Column(name = "created_at")
    public Long createdAt = System.currentTimeMillis() / 1000;

    @Column(name = "updated_at")
    public Long updatedAt = System.currentTimeMillis() / 1000;
}

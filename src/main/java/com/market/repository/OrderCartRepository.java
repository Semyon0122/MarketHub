package com.market.repository;

import com.market.domain.OrderCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderCartRepository extends JpaRepository<OrderCart, Long> {
    List<OrderCart> findAllByUser_UserId(Long userId);

}
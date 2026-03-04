package com.market.service;

import com.market.domain.OrderCart;
import com.market.domain.UserProfile;
import com.market.repository.OrderCartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderCartService {
    @Autowired
    private OrderCartRepository orderCartRepository;

    public List<OrderCart> findAllByUserId(Long userId) {
        return orderCartRepository.findAllByUser_UserId(userId);
    }

    public void saveOrderCart(OrderCart orderCart) {
        orderCartRepository.save(orderCart);
    }
}

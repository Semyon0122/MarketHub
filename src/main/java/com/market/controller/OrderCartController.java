package com.market.controller;

import com.market.domain.OrderCart;
import com.market.domain.Product;
import com.market.domain.UserProfile;
import com.market.security.UserDetailsImpl;
import com.market.service.OrderCartService;
import com.market.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderCartController {
    @Autowired
    private final OrderCartService orderCartService;

    @Autowired
    private final UserService userService;

    @GetMapping(value = "/cart")
    public ResponseEntity<Object> getCartByUser(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        UserProfile user = userService.findUserByEmail(userDetails.getEmail());
        return new ResponseEntity<>(orderCartService.findAllByUserId(user.getUserId()), HttpStatus.OK);
    }

    @PostMapping(value = "/feed")
    public ResponseEntity<Object> addProductToCart(
            @RequestBody Product product,
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        UserProfile user = userService.findUserByEmail(userDetails.getEmail());
        OrderCart orderCart = OrderCart.builder()
                .user(user)
                .product(product)
                .orderPrice(product.getPrice())
                .build();
        orderCartService.saveOrderCart(orderCart);
        return new ResponseEntity<>("post is successful", HttpStatus.OK);
    }
}
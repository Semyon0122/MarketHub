package com.market.domain;

import com.market.domain.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_carts")
public class OrderCart { // заказ когда добавлен в корзину, заказан и т.д.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_card_id", nullable = false)
    public Long orderCardId;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    public UserProfile user;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    public Product product;

    @Builder.Default
    @Column(name = "order_status")
    public OrderStatus orderStatus = OrderStatus.IN_CART;

    @Column(name = "order_price") // цена статична после оформления заказа
    public Double orderPrice;
}
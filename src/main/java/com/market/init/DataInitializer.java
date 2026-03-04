package com.market.init;

import com.market.domain.Product;
import com.market.domain.Review;
import com.market.domain.UserProfile;
import com.market.domain.enums.CategoryProduct;
import com.market.domain.enums.Gender;
import com.market.domain.enums.ProductStatus;
import com.market.service.ProductService;
import com.market.service.ReviewService;
import com.market.service.UserService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class DataInitializer implements ApplicationRunner {
    private final UserService userService;
    private final ProductService productService;
    private final ReviewService reviewService;

    public DataInitializer(UserService userService, ProductService productService, ReviewService reviewService) {
        this.userService = userService;
        this.productService = productService;
        this.reviewService = reviewService;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
//        UserProfile user = new UserProfile();
//        user.setName("Semyon");
//        user.setSurname("Shevchenko");
//        user.setGender(Gender.MALE);
//        user.setEmail("semyon0122@mail.ru");
//        user.setPhoneNumber("+79612804847");
//        user.setPasswordHash("sema220106t");
//        userService.saveUser(user);
//
//        Product product = new Product();
//        product.setTitle("OnePlus 15, CN 12/256");
//        product.setPrice(47099.0);
//        product.setCategory(CategoryProduct.ELECTRONICS);
//        product.setDescription("The modern smartphone with nice camera and powerful chip, 12 RAM, 256 ROM");
//        product.setUser(userService.findUserById(1L).get());
//        product.setProductStatus(ProductStatus.PUBLISHED);
//        productService.saveProduct(product);

//        Review review = new Review();
//        review.setUser(userService.findUserById(1L).get());
//        review.setProduct(productService.findProductById(UUID.fromString("5f0831f2-90ee-4228-88a7-20ce6647d4e2")).get());
//        review.setRating(4.5);
//        review.setComment("good phone");
//        review.setAdvantages("adv");
//        review.setDefects("dfcs");
//        reviewService.saveReview(review);
    }

//    {
//        "name": "Danil",
//            "surname": "Malik",
//            "gender": "MALE",
//            "password": "danil09092006j",
//            "email": "Danil0909@mail.ru",
//            "phoneNumber": "+79614344483"
//    }
}

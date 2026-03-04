package com.market.controller;

import com.market.domain.UserProfile;
import com.market.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/profile/{id}")
    public ResponseEntity<Object> getUser(@PathVariable("id") Long id) {
        return new ResponseEntity<>(userService.findUserById(id), HttpStatus.OK);
    }

//    @GetMapping(value = "/profiles")
//    public ResponseEntity<Object> getUsers() {
//        List<Optional<UserProfile>> users = new ArrayList<>();
//        for (long i = 1L; i < 1000; ++i) {
//            users.add(userService.findUserById(i));
//        }
//        return new ResponseEntity<>(users, HttpStatus.OK);
//    }

    @PostMapping(value = "/profile")
    public ResponseEntity<Object> postUser(@RequestBody UserProfile newUser) {
        newUser.setUserId(null);
        userService.saveUser(newUser);
        return new ResponseEntity<>("post is successful", HttpStatus.OK);
    }

    @DeleteMapping(value = "/profile/{id}")
    public ResponseEntity<Object> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUserById(id);
        return new ResponseEntity<>("delete is successful", HttpStatus.OK);
    }

    @PutMapping(value = "/profile/{id}")
    public ResponseEntity<Object> putCar(@PathVariable("id") Long id, @RequestBody UserProfile user) {
        userService.deleteUserById(id);
        user.setUserId(id);
        userService.saveUser(user);
        return new ResponseEntity<>("put is successful", HttpStatus.OK);
    }
}
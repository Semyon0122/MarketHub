package com.market.service;

import com.market.domain.UserProfile;
import com.market.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserService userService;

    @Autowired
    public UserDetailsServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetailsImpl loadUserByUsername(String username) throws UsernameNotFoundException { // здесь в username пишем email для перегрузки
        UserProfile user = userService.findUserByEmail(username);

        return UserDetailsImpl.builder()
                .username(user.getName())
                .password(user.getPasswordHash())
                .email(user.getEmail())
                .build();
    }
}

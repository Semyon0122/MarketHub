package com.market.service;

import com.market.domain.UserProfile;
import com.market.domain.enums.Gender;
import com.market.security.UserDetailsImpl;
import com.market.security.jwt.JwtAuthenticationResponse;
import com.market.service.dto.SignInRequestDTO;
import com.market.service.dto.SignUpRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserService userService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;


    public ResponseEntity<?> signUp(SignUpRequestDTO request) {

        if (userService.existsByEmail(request.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email is already taken");
        }

        String passwordHash = passwordEncoder.encode(request.getPassword());

        UserProfile user = UserProfile.builder()
                .name(request.getUsername())
                .surname(request.getSurname())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .passwordHash(passwordHash)
                .gender(request.getGender().equals("male") ? Gender.MALE :
                        (request.getGender().equals("female") ? Gender.FEMALE : Gender.ANOTHER))
                .build();

        UserDetailsImpl userDetails = UserDetailsImpl.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordHash)
                .build();

        userService.saveUser(user);

        String jwt = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new JwtAuthenticationResponse(jwt));
    }

    public ResponseEntity<?> signIn(SignInRequestDTO request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            String jwt = jwtService.generateToken(userDetails);

            return ResponseEntity.ok(new JwtAuthenticationResponse(jwt));
        } catch (BadCredentialsException ex) {
            // Неверный логин/пароль
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid login or password");
        } catch (AuthenticationException ex) {
            // другие ошибки аутентификации
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Authentication failed");
        }
    }
}

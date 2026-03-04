package com.market.domain;

import com.market.domain.enums.Gender;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.userdetails.User;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    public Long userId;

    @Column(name = "name")
    public String name;

    @Column(name = "surname")
    public String surname;

    @Column(name = "gender")
    public Gender gender;

    @Column(name = "password_hash")
    public String passwordHash;

    @Builder.Default
    @Column(name = "password_updated_at")
    public Long passwordUpdatedAt = System.currentTimeMillis() / 1000;

    @Column(name = "email")
    public String email;

    @Column(name = "phone_number")
    public String phoneNumber;

    @Column(name = "created_at")
    public final Long createdAt = System.currentTimeMillis() / 1000;

}
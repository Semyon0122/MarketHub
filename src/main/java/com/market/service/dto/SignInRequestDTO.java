package com.market.service.dto;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class SignInRequestDTO {
    @Email(message = "Неверный формат электронной почты")
    @NotBlank(message = "Поле 'email' не может быть пустым")
    private String email;

    @Size(min = 8, max = 255, message = "Длина пароля должна быть от 8 до 255 символов")
    @NotBlank(message = "Пароль не может быть пустым")
    private String password;
}

package ru.jest220.volunteering.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Укажите корректный адрес электронной почты")
    @Size(min = 5, max = 255, message = "Email должен быть от 5 до 255 символов")
    @Column(name = "email", unique = true)
    private String email;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 6, max = 255, message = "Пароль должен быть от 6 до 255 символов")
    @Column(name = "password")
    private String password;

    @NotBlank(message = "ФИО не может быть пустым")
    @Size(min = 3, max = 255, message = "ФИО должно быть от 3 до 255 символов")
    @Column(name = "full_name")
    private String fullName;

    @Pattern(regexp = "^\\+?\\d{10,15}$", message = "Укажите корректный номер телефона")
    @Size(max = 20, message = "Номер телефона не может быть длиннее 20 символов")
    @Column(name = "phone")
    private String phone;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public abstract String getRoleName();
}

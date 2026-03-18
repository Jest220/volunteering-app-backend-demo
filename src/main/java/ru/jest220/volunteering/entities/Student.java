package ru.jest220.volunteering.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import ru.jest220.volunteering.validation.groups.StudentValidation;

@Data
@NoArgsConstructor
@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {

    @NotBlank(groups = StudentValidation.class, message = "Номер студенческого билета не может быть пустым")
    @Size(min = 5, max = 20, message = "Номер студенческого билета должен быть от 5 до 20 символов")
    @Column(name = "student_card_number", unique = true)
    private String studentCardNumber;

    @NotBlank(groups = StudentValidation.class, message = "Название факультета не может быть пустым")
    @Size(min = 2, max = 100, message = "Название факультета должно быть от 2 до 100 символов")
    @Column(name = "faculty")
    private String faculty;

    @NotNull(groups = StudentValidation.class, message = "Курс не может быть пустым")
    @Min(value = 1, message = "Курс должен быть больше нуля")
    @Max(value = 6, message = "Курс должен быть меньше или равен шести")
    @Column(name = "course")
    private Integer course;

    @NotBlank(groups = StudentValidation.class, message = "Название группы не должно быть пустым")
    @Size(min = 2, max = 20, message = "Название группы должно быть от 2 до 20 символов")
    @Column(name = "group_name")
    private String groupName;

    @Override
    public String getRoleName() {
        return "STUDENT";
    }
}


package ru.jest220.volunteering.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.jest220.volunteering.validation.groups.ProfessorValidation;

@Data
@NoArgsConstructor
@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends User {

    @NotBlank(groups = ProfessorValidation.class, message = "Кафедра не может быть пустой")
    @Size(min = 2, max = 100, message = "Кафедра должна содержать от 2 до 100 символов")
    @Column(name = "department")
    private String department;

    @Size(min = 2, max = 100, message = "Должность должна содержать от 2 до 100 символов")
    @Column(name = "position")
    private String position;

    @Override
    public String getRoleName() {
        return "PROFESSOR";
    }
}

